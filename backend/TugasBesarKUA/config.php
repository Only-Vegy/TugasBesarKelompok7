<?php
ob_start();
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Headers: *");
header("Content-Type: application/json; charset=UTF-8");

$host = "localhost";
$user = "root";
$pass = "";
$db = "db_kua";

try {
    mysqli_report(MYSQLI_REPORT_OFF);
    $conn = @new mysqli($host, $user, $pass, $db);
    if ($conn->connect_error) {
        $db = "kua_db";
        $conn = @new mysqli($host, $user, $pass, $db);
    }

    if ($conn->connect_error) {
        if (ob_get_length()) ob_clean();
        echo json_encode([
            "status" => false,
            "message" => "Koneksi Database Gagal: " . $conn->connect_error
        ]);
        exit();
    }
} catch (Throwable $e) {
    if (ob_get_length()) ob_clean();
    echo json_encode([
        "status" => false,
        "message" => "Database Error: " . $e->getMessage()
    ]);
    exit();
}
