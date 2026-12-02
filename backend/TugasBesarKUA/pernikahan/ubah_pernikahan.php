<?php
require_once '../config.php';
try {
    $id            = $_POST['id'] ?? '';
    $nama_suami    = $_POST['nama_suami'] ?? '';
    $nik_suami     = $_POST['nik_suami'] ?? '';
    $nama_istri    = $_POST['nama_istri'] ?? '';
    $nik_istri     = $_POST['nik_istri'] ?? '';
    $tanggal_nikah = $_POST['tanggal_nikah'] ?? date('Y-m-d');
    $lokasi        = $_POST['lokasi'] ?? '';
    $penghulu_in   = $_POST['penghulu'] ?? '';
    $status        = $_POST['status'] ?? 'Terdaftar';

    $penghulu_id = 1;
    if (is_numeric($penghulu_in) && (int)$penghulu_in > 0) {
        $penghulu_id = (int)$penghulu_in;
    } else if (!empty($penghulu_in) && $penghulu_in !== 'Belum Ditentukan') {
        $stmtH = $conn->prepare("SELECT id FROM penghulu WHERE nama = ?");
        if ($stmtH) {
            $stmtH->bind_param("s", $penghulu_in);
            $stmtH->execute();
            $resH = $stmtH->get_result();
            if ($resH && $resH->num_rows > 0) {
                $penghulu_id = (int)$resH->fetch_assoc()['id'];
            }
        }
    }

    $sql = "UPDATE pernikahan SET nama_suami=?, nik_suami=?, nama_istri=?, nik_istri=?, tanggal_nikah=?, lokasi=?, penghulu_id=?, status=? WHERE id=?";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("ssssssisi", $nama_suami, $nik_suami, $nama_istri, $nik_istri, $tanggal_nikah, $lokasi, $penghulu_id, $status, $id);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Mengubah Data Pernikahan"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Mengubah: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
