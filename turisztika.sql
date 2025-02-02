-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 02, 2025 at 09:18 AM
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
-- Database: `turisztika`
--

-- --------------------------------------------------------

--
-- Table structure for table `esemeny`
--

CREATE TABLE `esemeny` (
  `esemeny_id` smallint(5) UNSIGNED NOT NULL,
  `esemeny_helyszin` varchar(35) NOT NULL,
  `esemeny_datum` date NOT NULL,
  `esemeny_tema` varchar(35) NOT NULL,
  `esemeny_ar` smallint(5) UNSIGNED NOT NULL,
  `latogato_id` mediumint(8) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

-- --------------------------------------------------------

--
-- Table structure for table `jegytipus`
--

CREATE TABLE `jegytipus` (
  `jegytipus_id` tinyint(4) UNSIGNED NOT NULL,
  `jegytipus_megnevezes` varchar(25) NOT NULL,
  `jegytipus_szorzo` float NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

--
-- Dumping data for table `jegytipus`
--

INSERT INTO `jegytipus` (`jegytipus_id`, `jegytipus_megnevezes`, `jegytipus_szorzo`) VALUES
(1, 'Gyermek/Nyugdijas', 0),
(2, 'Diak', 0.5),
(3, 'Felnott', 1),
(4, 'Csoportos(4)', 3.8);

-- --------------------------------------------------------

--
-- Table structure for table `latogato`
--

CREATE TABLE `latogato` (
  `latogato_id` mediumint(8) UNSIGNED NOT NULL,
  `latogato_nev` varchar(35) NOT NULL,
  `latogato_nemzetiseg` varchar(35) NOT NULL,
  `latogato_datum` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `jegytipus_id` tinyint(3) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `esemeny`
--
ALTER TABLE `esemeny`
  ADD PRIMARY KEY (`esemeny_id`),
  ADD UNIQUE KEY `esemeny_resztvevok` (`latogato_id`);

--
-- Indexes for table `jegytipus`
--
ALTER TABLE `jegytipus`
  ADD PRIMARY KEY (`jegytipus_id`);

--
-- Indexes for table `latogato`
--
ALTER TABLE `latogato`
  ADD PRIMARY KEY (`latogato_id`),
  ADD UNIQUE KEY `latogato_jegyId` (`jegytipus_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `esemeny`
--
ALTER TABLE `esemeny`
  MODIFY `esemeny_id` smallint(5) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `jegytipus`
--
ALTER TABLE `jegytipus`
  MODIFY `jegytipus_id` tinyint(4) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `latogato`
--
ALTER TABLE `latogato`
  MODIFY `latogato_id` mediumint(8) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `esemeny`
--
ALTER TABLE `esemeny`
  ADD CONSTRAINT `esemeny_ibfk_1` FOREIGN KEY (`latogato_id`) REFERENCES `latogato` (`latogato_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `latogato`
--
ALTER TABLE `latogato`
  ADD CONSTRAINT `latogato_ibfk_1` FOREIGN KEY (`jegytipus_id`) REFERENCES `jegytipus` (`jegytipus_id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
