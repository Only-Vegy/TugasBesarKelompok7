<?php
require_once '../config.php';

try {
    $nip     = $_POST['nip'] ?? '';
    $nama    = $_POST['nama'] ?? '';
    $jabatan = $_POST['jabatan'] ?? '';
    $no_hp   = $_POST['no_hp'] ?? '';
    $alamat  = $_POST['alamat'] ?? '';

    $stmt = $conn->prepare("INSERT INTO penghulu (nip, nama, jabatan, no_hp, alamat) VALUES (?, ?, ?, ?, ?)");
    $stmt->bind_param("sssss", $nip, $nama, $jabatan, $no_hp, $alamat);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Menyimpan Data Penghulu"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Menyimpan: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => "Error: " . $e->getMessage()]);
}
