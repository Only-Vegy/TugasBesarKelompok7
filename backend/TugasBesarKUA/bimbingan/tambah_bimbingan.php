<?php
require_once '../config.php';
try {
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

    $sql = "INSERT INTO bimbingan_pranikah (pernikahan_id, jam_bimbingan, tanggal_bimbingan, materi, status) VALUES (?, ?, ?, ?, ?)";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("issss", $pernikahan_id, $jam_bimbingan, $tanggal_bimbingan, $materi, $status);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Menyimpan Bimbingan"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Menyimpan: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
