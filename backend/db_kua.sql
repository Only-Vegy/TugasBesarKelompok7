-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 02 Des 2026 pada 08.16
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_kua`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `bimbingan_pranikah`
--

CREATE TABLE `bimbingan_pranikah` (
  `id` int(11) NOT NULL,
  `pernikahan_id` int(11) NOT NULL,
  `jam_bimbingan` varchar(20) NOT NULL,
  `tanggal_bimbingan` varchar(20) NOT NULL,
  `materi` varchar(150) NOT NULL,
  `status` enum('Dijadwalkan','Selesai','Tidak Hadir') DEFAULT 'Dijadwalkan'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `bimbingan_pranikah`
--

INSERT INTO `bimbingan_pranikah` (`id`, `pernikahan_id`, `jam_bimbingan`, `tanggal_bimbingan`, `materi`, `status`) VALUES
(2, 1, '09.00 WIB', '2026-11-20', 'Keluarga Bahagia Lahir Batin', 'Dijadwalkan'),
(3, 3, '09:00 WIB', '28-12-2026', 'Keluarga Rukun Selalu Diberkahi', 'Dijadwalkan'),
(4, 2, '08:00 WIB', '20-11-2026', 'Suami Bertanggung Jawab ', 'Selesai');

-- --------------------------------------------------------

--
-- Struktur dari tabel `penghulu`
--

CREATE TABLE `penghulu` (
  `id` int(11) NOT NULL,
  `nip` varchar(30) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `jabatan` varchar(100) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `alamat` varchar(200) DEFAULT ''
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `penghulu`
--

INSERT INTO `penghulu` (`id`, `nip`, `nama`, `jabatan`, `no_hp`, `alamat`) VALUES
(1, '198501012010011001', 'Ahmad Syarif, S.Ag, M.Ag', 'Penghulu Madya', '081234567890', 'Kacang Pedang'),
(2, '198803152012011002', 'Muhammad Ridwan, S.Ag', 'Penghulu Muda', '082198765432', 'Balun Ijuk');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pernikahan`
--

CREATE TABLE `pernikahan` (
  `id` int(11) NOT NULL,
  `nama_suami` varchar(100) NOT NULL,
  `nik_suami` varchar(16) NOT NULL,
  `nama_istri` varchar(100) NOT NULL,
  `nik_istri` varchar(16) NOT NULL,
  `tanggal_nikah` varchar(20) NOT NULL,
  `lokasi` varchar(200) NOT NULL,
  `penghulu_id` int(11) DEFAULT NULL,
  `status` enum('Didaftar','Terdaftar','Selesai','Batal') DEFAULT 'Didaftar'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pernikahan`
--

INSERT INTO `pernikahan` (`id`, `nama_suami`, `nik_suami`, `nama_istri`, `nik_istri`, `tanggal_nikah`, `lokasi`, `penghulu_id`, `status`) VALUES
(1, 'Budi Santoso', '3201123456780001', 'Siti Aminah', '3201123456780002', '2026-12-15', 'Masjid Agung Kota', 1, 'Terdaftar'),
(2, 'Vegy', '1102411044', 'Selena', '1102411077', '20-11-2026', 'UBB', 2, 'Selesai'),
(3, 'Ramadani', '1102412044', 'Nayla', '1102411066', '20-1-2027', 'Kos Pelangi Pagarawan', 1, 'Terdaftar');

-- --------------------------------------------------------

--
-- Struktur dari tabel `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `role` enum('admin','user') DEFAULT 'user',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `nama`, `role`, `created_at`) VALUES
(2, 'vegy', '$2y$10$1ukVASN3ldEa0H3CjpIVceFDQQOovssWOmsEJTOUo4DOrrLCIBwkm', 'vegy', 'admin', '2026-11-29 10:20:35'),
(3, 'admin', '$2y$10$4jOL6sr3/OXOOd8rYvH/JuaBfQNxqf4FfqsdJIZSkzFbRNIJO7fVm', 'admin', 'admin', '2026-11-29 11:22:16'),
(5, 'rama', '$2y$10$tE/zYEqEZXT5lcd/PvLFzuirQP8T9JJNz7XDiiwiYr9gIF1vJ9Z7y', 'rama', 'user', '2026-11-30 16:27:47'),
(6, 'pujangga', '$2y$10$EohGLnNG3Wockki.zmM71.gQVA1G5GCDyXWeUFYHu0UH7O7c2rek.', 'Pujangga', 'user', '2026-11-30 17:01:46');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `bimbingan_pranikah`
--
ALTER TABLE `bimbingan_pranikah`
  ADD PRIMARY KEY (`id`),
  ADD KEY `pernikahan_id` (`pernikahan_id`);

--
-- Indeks untuk tabel `penghulu`
--
ALTER TABLE `penghulu`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nip` (`nip`);

--
-- Indeks untuk tabel `pernikahan`
--
ALTER TABLE `pernikahan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `penghulu_id` (`penghulu_id`);

--
-- Indeks untuk tabel `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `bimbingan_pranikah`
--
ALTER TABLE `bimbingan_pranikah`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT untuk tabel `penghulu`
--
ALTER TABLE `penghulu`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT untuk tabel `pernikahan`
--
ALTER TABLE `pernikahan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT untuk tabel `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `bimbingan_pranikah`
--
ALTER TABLE `bimbingan_pranikah`
  ADD CONSTRAINT `bimbingan_pranikah_ibfk_1` FOREIGN KEY (`pernikahan_id`) REFERENCES `pernikahan` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `pernikahan`
--
ALTER TABLE `pernikahan`
  ADD CONSTRAINT `pernikahan_ibfk_1` FOREIGN KEY (`penghulu_id`) REFERENCES `penghulu` (`id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
