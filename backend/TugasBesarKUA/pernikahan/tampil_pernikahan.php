<?php
require_once '../config.php';
try {
    $sql = "SELECT p.*, h.nama AS nama_penghulu
            FROM pernikahan p
            LEFT JOIN penghulu h ON p.penghulu_id = h.id
            ORDER BY p.nama_suami ASC";
    $result = $conn->query($sql);
    if (!$result) {
        $result = $conn->query("SELECT * FROM pernikahan ORDER BY id DESC");
    }

    $data = [];
    if ($result) {
        while ($row = $result->fetch_assoc()) {
            $row['id'] = (string)$row['id'];
            if (isset($row['nama_penghulu']) && !empty($row['nama_penghulu'])) {
                $row['penghulu'] = $row['nama_penghulu'];
            } elseif (isset($row['penghulu'])) {
                $row['penghulu'] = trim($row['penghulu']);
            } else {
                $row['penghulu'] = "Belum Ditentukan";
            }
            $data[] = $row;
        }
    }
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => true, "message" => "Berhasil Tampil", "data" => $data]);
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode(["success" => false, "message" => $e->getMessage(), "data" => []]);
}
