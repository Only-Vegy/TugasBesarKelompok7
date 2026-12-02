<?php
require_once '../config.php';

try {
    $username = $_POST['username'] ?? '';
    $password = $_POST['password'] ?? '';

    if (empty($username) || empty($password)) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Username dan Password tidak boleh kosong"]);
        exit();
    }

    $stmt = $conn->prepare("SELECT id, username, password, nama, role FROM users WHERE username = ?");
    $stmt->bind_param("s", $username);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $user = $result->fetch_assoc();
        if (password_verify($password, $user['password'])) {
            if (ob_get_length()) ob_clean();
            echo json_encode([
                "success" => true,
                "message" => "Login Berhasil",
                "nama_lengkap" => $user['nama'],
                "role" => $user['role']
            ]);
        } else {
            if (ob_get_length()) ob_clean();
            echo json_encode(["success" => false, "message" => "Password Salah"]);
        }
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Username Tidak Ditemukan"]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => "Error: " . $e->getMessage()]);
}
