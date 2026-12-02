<?php
require_once '../config.php';
try {
    $username = $_POST['username'] ?? '';
    $password = $_POST['password'] ?? '';
    $nama     = $_POST['nama'] ?? '';
    $role     = $_POST['role'] ?? 'user';

    $hashed = password_hash($password, PASSWORD_BCRYPT);
    $stmt = $conn->prepare("INSERT INTO users (username, password, nama, role) VALUES (?, ?, ?, ?)");
    $stmt->bind_param("ssss", $username, $hashed, $nama, $role);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Menyimpan User"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Menyimpan: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
