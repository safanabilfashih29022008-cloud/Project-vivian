-- phpMyAdmin SQL Dump
-- Database: `db_kas`

-- 1. Membuat database jika belum ada, lalu menggunakannya
CREATE DATABASE IF NOT EXISTS `db_kas`;
USE `db_kas`;

-- 2. Menghapus tabel jika sudah ada sebelumnya (mencegah error/duplikat)
DROP TABLE IF EXISTS `tb_transaksi`;

-- 3. Membuat struktur tabel `tb_transaksi`
CREATE TABLE `tb_transaksi` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `tanggal` varchar(50) NOT NULL,
  `keterangan` varchar(100) NOT NULL,
  `tipe` varchar(50) NOT NULL,
  `nominal` double NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 4. Menambahkan beberapa contoh data awal (Dummy Data)
INSERT INTO `tb_transaksi` (`tanggal`, `keterangan`, `tipe`, `nominal`) VALUES
('20-06-2026 08:00', 'Modal Awal Usaha', 'Kas Masuk', 10000000),
('20-06-2026 09:30', 'Beli ATK (Kertas, Pena)', 'Kas Keluar', 150000),
('20-06-2026 13:15', 'Uang Makan Siang Karyawan', 'Kas Keluar', 100000),
('20-06-2026 15:45', 'Pembayaran Client A', 'Kas Masuk', 2500000);

COMMIT;