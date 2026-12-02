<?php
require_once '../config.php';
try {
    $id = $_POST['id'] ?? '';
    $stmt = $conn->prepare("DELETE FROM bimbingan_pranikah WHERE id=?");
    $stmt->bind_param("i", $id);
    if ($stmt->execute()) {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => true, "message" => "Berhasil Menghapus Bimbingan"]);
    } else {
        if (ob_get_length()) ob_clean();
        echo json_encode(["success" => false, "message" => "Gagal Menghapus: " . $stmt->error]);
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage()]);
}
