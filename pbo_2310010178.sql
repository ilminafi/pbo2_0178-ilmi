-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 14, 2026 at 02:13 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010178`
--

-- --------------------------------------------------------

--
-- Table structure for table `tb_admin`
--

CREATE TABLE `tb_admin` (
  `id_admin` int(11) NOT NULL,
  `nama_admin` varchar(100) NOT NULL,
  `email_admin` varchar(100) NOT NULL,
  `pass_admin` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_admin`
--

INSERT INTO `tb_admin` (`id_admin`, `nama_admin`, `email_admin`, `pass_admin`) VALUES
(1, 'IlmiNafi', 'ilmi@gmail.com', '123'),
(2, 'usman', 'mans@gmail.com', '123');

-- --------------------------------------------------------

--
-- Table structure for table `tb_bagian`
--

CREATE TABLE `tb_bagian` (
  `id_bagian` int(11) NOT NULL,
  `nama_bagian` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_bagian`
--

INSERT INTO `tb_bagian` (`id_bagian`, `nama_bagian`) VALUES
(3, 'Kearsipan'),
(1, 'Manager'),
(2, 'TI');

-- --------------------------------------------------------

--
-- Table structure for table `tb_disposisi`
--

CREATE TABLE `tb_disposisi` (
  `id_disposisi` int(11) NOT NULL,
  `id_suratmasuk` int(11) NOT NULL,
  `id_bagian` int(11) NOT NULL,
  `catatan` text DEFAULT NULL,
  `tgl_disposisi` text DEFAULT current_timestamp(),
  `baca` enum('Y','N') DEFAULT 'N'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_disposisi`
--

INSERT INTO `tb_disposisi` (`id_disposisi`, `id_suratmasuk`, `id_bagian`, `catatan`, `tgl_disposisi`, `baca`) VALUES
(1, 1, 1, 'Rapat Bulanan PT Maju', '12 November 2025', 'Y'),
(2, 3, 1, 'Permintaan persetujuan peminjaman barang', '14 Januari 2026', 'Y'),
(3, 4, 1, 'Surat Undangan Rapat Gabungan dari Pusat', '13 Januari 2026', 'Y');

-- --------------------------------------------------------

--
-- Table structure for table `tb_klasifikasi`
--

CREATE TABLE `tb_klasifikasi` (
  `id_klasifikasi` int(11) NOT NULL,
  `nama_klasifikasi` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_klasifikasi`
--

INSERT INTO `tb_klasifikasi` (`id_klasifikasi`, `nama_klasifikasi`) VALUES
(3, 'PERMOHONAN'),
(4, 'PERSETUJUAN'),
(1, 'UNDANGAN');

-- --------------------------------------------------------

--
-- Table structure for table `tb_suratkeluar`
--

CREATE TABLE `tb_suratkeluar` (
  `id_suratkeluar` int(11) NOT NULL,
  `tanggal_surat` text NOT NULL,
  `pengolah` varchar(100) NOT NULL,
  `tujuan_surat` varchar(100) NOT NULL,
  `perihal` text DEFAULT NULL,
  `nomor_surat` varchar(100) NOT NULL,
  `id_admin` int(11) NOT NULL,
  `id_klasifikasi` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_suratkeluar`
--

INSERT INTO `tb_suratkeluar` (`id_suratkeluar`, `tanggal_surat`, `pengolah`, `tujuan_surat`, `perihal`, `nomor_surat`, `id_admin`, `id_klasifikasi`) VALUES
(1, '11 November 2025', 'HRD', 'Karyawan', 'Undangan Rapat', '001/RAPAT/XI/2025', 1, 1),
(2, '14 Januari 2026', 'Humas', 'PT Maju Bersama sama', 'Balasan Permohonan Peminjaman Barang', '014/SBPPB/PTSKUY/I/2026', 1, 4),
(3, '13 Januari 2026', 'PT Maju Bersama Pusat', 'PT Maju Bersama Cabang', 'Undangan Rapat Gabungan', '025/SURG/PTMB/I/2026', 1, 1);

-- --------------------------------------------------------

--
-- Table structure for table `tb_suratmasuk`
--

CREATE TABLE `tb_suratmasuk` (
  `id_suratmasuk` int(11) NOT NULL,
  `no_agenda` varchar(50) NOT NULL,
  `nomor_surat` varchar(100) NOT NULL,
  `tanggal_surat` text NOT NULL,
  `tanggal_terima` text NOT NULL,
  `sumber_surat` varchar(100) NOT NULL,
  `perihal` text DEFAULT NULL,
  `id_admin` int(11) NOT NULL,
  `id_klasifikasi` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tb_suratmasuk`
--

INSERT INTO `tb_suratmasuk` (`id_suratmasuk`, `no_agenda`, `nomor_surat`, `tanggal_surat`, `tanggal_terima`, `sumber_surat`, `perihal`, `id_admin`, `id_klasifikasi`) VALUES
(1, '001', '001/RAPAT/XI/2025', '11 November 2025', '12 November 2025', 'Manajer', 'Rapat Bulanan ', 1, 1),
(2, '002', '007/UUB/SKUYS/I/2026', '10 Januari 2026', '12 Januari 2026', 'Pemerintah Kota', 'Undangan Upacara', 1, 1),
(3, '003', '028/SPB/PTMB/I/2026', '13 Januari 2026', '14 Januari 2026', 'PT Maju Bersama sama', 'Permohonan Peminjaman Barang', 1, 3),
(4, '004', '025/SURG/PTMB/I/2026', '13 Januari 2026', '14 Januari 2026', 'PT Maju Bersama Pusat', 'Undangan Rapat Gabungan', 1, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tb_admin`
--
ALTER TABLE `tb_admin`
  ADD PRIMARY KEY (`id_admin`),
  ADD UNIQUE KEY `email_admin` (`email_admin`);

--
-- Indexes for table `tb_bagian`
--
ALTER TABLE `tb_bagian`
  ADD PRIMARY KEY (`id_bagian`),
  ADD UNIQUE KEY `nama_bagian` (`nama_bagian`);

--
-- Indexes for table `tb_disposisi`
--
ALTER TABLE `tb_disposisi`
  ADD PRIMARY KEY (`id_disposisi`),
  ADD KEY `id_suratmasuk` (`id_suratmasuk`),
  ADD KEY `id_bagian` (`id_bagian`);

--
-- Indexes for table `tb_klasifikasi`
--
ALTER TABLE `tb_klasifikasi`
  ADD PRIMARY KEY (`id_klasifikasi`),
  ADD UNIQUE KEY `nama_klasifikasi` (`nama_klasifikasi`);

--
-- Indexes for table `tb_suratkeluar`
--
ALTER TABLE `tb_suratkeluar`
  ADD PRIMARY KEY (`id_suratkeluar`),
  ADD UNIQUE KEY `nomor_surat` (`nomor_surat`),
  ADD KEY `id_admin` (`id_admin`),
  ADD KEY `id_klasifikasi` (`id_klasifikasi`);

--
-- Indexes for table `tb_suratmasuk`
--
ALTER TABLE `tb_suratmasuk`
  ADD PRIMARY KEY (`id_suratmasuk`),
  ADD UNIQUE KEY `no_agenda` (`no_agenda`),
  ADD KEY `id_admin` (`id_admin`),
  ADD KEY `id_klasifikasi` (`id_klasifikasi`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `tb_bagian`
--
ALTER TABLE `tb_bagian`
  MODIFY `id_bagian` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tb_disposisi`
--
ALTER TABLE `tb_disposisi`
  MODIFY `id_disposisi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `tb_klasifikasi`
--
ALTER TABLE `tb_klasifikasi`
  MODIFY `id_klasifikasi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `tb_disposisi`
--
ALTER TABLE `tb_disposisi`
  ADD CONSTRAINT `tb_disposisi_ibfk_1` FOREIGN KEY (`id_suratmasuk`) REFERENCES `tb_suratmasuk` (`id_suratmasuk`),
  ADD CONSTRAINT `tb_disposisi_ibfk_2` FOREIGN KEY (`id_bagian`) REFERENCES `tb_bagian` (`id_bagian`);

--
-- Constraints for table `tb_suratkeluar`
--
ALTER TABLE `tb_suratkeluar`
  ADD CONSTRAINT `tb_suratkeluar_ibfk_1` FOREIGN KEY (`id_admin`) REFERENCES `tb_admin` (`id_admin`),
  ADD CONSTRAINT `tb_suratkeluar_ibfk_2` FOREIGN KEY (`id_klasifikasi`) REFERENCES `tb_klasifikasi` (`id_klasifikasi`);

--
-- Constraints for table `tb_suratmasuk`
--
ALTER TABLE `tb_suratmasuk`
  ADD CONSTRAINT `tb_suratmasuk_ibfk_1` FOREIGN KEY (`id_admin`) REFERENCES `tb_admin` (`id_admin`),
  ADD CONSTRAINT `tb_suratmasuk_ibfk_2` FOREIGN KEY (`id_klasifikasi`) REFERENCES `tb_klasifikasi` (`id_klasifikasi`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
