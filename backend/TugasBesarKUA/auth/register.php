<?php
require_once '../config.php';

try {
    $username = $_POST['username'] ?? '';
    $password = $_POST['password'] ?? '';
    $nama     = $_POST['nama'] ?? '';

    if (empty($username) || empty($password) || empty($nama)) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Semua field harus diisi"]);
        exit();
    }

    $checkStmt = $conn->prepare("SELECT id FROM users WHERE username = ?");
    $checkStmt->bind_param("s", $username);
    $checkStmt->execute();
    if ($checkStmt->get_result()->num_rows > 0) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Username Sudah Terdaftar"]);
        exit();
    }

    $hashed = password_hash($password, PASSWORD_BCRYPT);
    $stmt = $conn->prepare("INSERT INTO users (username, password, nama, role) VALUES (?, ?, ?, 'user')");
    $stmt->bind_param("sss", $username, $hashed, $nama);

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Registrasi Berhasil"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Mendaftar: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => "Error: " . $e->getMessage()]);
}
