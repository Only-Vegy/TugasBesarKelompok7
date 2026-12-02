<?php
require_once '../config.php';
try {
    $id       = $_POST['id'] ?? '';
    $username = $_POST['username'] ?? '';
    $nama     = $_POST['nama'] ?? '';
    $role     = $_POST['role'] ?? 'user';
    $password = $_POST['password'] ?? '';

    if (!empty($password)) {
        $hashed = password_hash($password, PASSWORD_BCRYPT);
        $stmt = $conn->prepare("UPDATE users SET username=?, nama=?, role=?, password=? WHERE id=?");
        $stmt->bind_param("ssssi", $username, $nama, $role, $hashed, $id);
    } else {
        $stmt = $conn->prepare("UPDATE users SET username=?, nama=?, role=? WHERE id=?");
        $stmt->bind_param("sssi", $username, $nama, $role, $id);
    }

    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Mengubah User"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Mengubah: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
