<?php
require_once '../config.php';

try {
    $id      = $_POST['id'] ?? '';
    $nip     = $_POST['nip'] ?? '';
    $nama    = $_POST['nama'] ?? '';
    $jabatan = $_POST['jabatan'] ?? '';
    $no_hp   = $_POST['no_hp'] ?? '';
    $alamat  = $_POST['alamat'] ?? '';

    $stmt = $conn->prepare("UPDATE penghulu SET nip=?, nama=?, jabatan=?, no_hp=?, alamat=? WHERE id=?");
    $stmt->bind_param("sssssi", $nip, $nama, $jabatan, $no_hp, $alamat, $id);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Mengubah Data Penghulu"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Mengubah: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => "Error: " . $e->getMessage()]);
}
