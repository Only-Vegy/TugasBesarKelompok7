<?php
require_once '../config.php';
try {
    $id                = $_POST['id'] ?? '';
    $nama_pasangan     = $_POST['nama_pasangan'] ?? '';
    $tanggal_bimbingan = $_POST['tanggal_bimbingan'] ?? date('Y-m-d');
    $jam_bimbingan     = $_POST['jam_bimbingan'] ?? '09:00 WIB';
    $materi            = $_POST['materi'] ?? '';
    $status            = $_POST['status'] ?? 'Dijadwalkan';

    $pernikahan_id = 1;
    $stmtP = $conn->prepare("SELECT id FROM pernikahan WHERE CONCAT(nama_suami, ' & ', nama_istri) LIKE ? OR nama_suami LIKE ? OR nama_istri LIKE ? LIMIT 1");
    if ($stmtP) {
        $likeStr = "%" . $nama_pasangan . "%";
        $stmtP->bind_param("sss", $likeStr, $likeStr, $likeStr);
        $stmtP->execute();
        $resP = $stmtP->get_result();
        if ($resP && $resP->num_rows > 0) {
            $pernikahan_id = (int)$resP->fetch_assoc()['id'];
        }
    }

    $sql = "UPDATE bimbingan_pranikah SET pernikahan_id=?, jam_bimbingan=?, tanggal_bimbingan=?, materi=?, status=? WHERE id=?";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("issssi", $pernikahan_id, $jam_bimbingan, $tanggal_bimbingan, $materi, $status, $id);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Mengubah Bimbingan"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Mengubah: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
