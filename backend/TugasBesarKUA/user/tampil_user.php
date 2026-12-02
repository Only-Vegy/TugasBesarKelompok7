<?php
require_once '../config.php';
try {
    $result = $conn->query("SELECT id, username, nama, role, created_at FROM users ORDER BY nama ASC");
    $data = [];
    if ($result) {
        while ($row = $result->fetch_assoc()) {
            $row['id'] = (string)$row['id'];
            $data[] = $row;
        }
    }
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => true, "message" => "Berhasil Tampil", "data" => $data]);
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage(), "data" => []]);
}
