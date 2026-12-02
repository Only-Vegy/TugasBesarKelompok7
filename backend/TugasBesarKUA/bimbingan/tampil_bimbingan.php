<?php
require_once '../config.php';
try {
    $sql = "SELECT b.*, CONCAT(p.nama_suami, ' & ', p.nama_istri) AS nama_pasangan
            FROM bimbingan_pranikah b
            LEFT JOIN pernikahan p ON b.pernikahan_id = p.id
            ORDER BY nama_pasangan ASC";
    $result = $conn->query($sql);
    if (!$result) {
        $result = $conn->query("SELECT * FROM bimbingan_pranikah ORDER BY id DESC");
    }

    $data = [];
    if ($result) {
        while ($row = $result->fetch_assoc()) {
            $row['id'] = (string)$row['id'];
            if (isset($row['nama_pasangan']) && !empty(trim($row['nama_pasangan'])) && trim($row['nama_pasangan']) !== '&') {
                $row['nama_pasangan'] = trim($row['nama_pasangan']);
            } elseif (isset($row['pernikahan_id'])) {
                $row['nama_pasangan'] = "Pasangan #" . $row['pernikahan_id'];
            } else {
                $row['nama_pasangan'] = "Pasangan Bimbingan";
            }
            if (!isset($row['jam_bimbingan']) || empty($row['jam_bimbingan'])) {
                $row['jam_bimbingan'] = "09:00 WIB";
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
