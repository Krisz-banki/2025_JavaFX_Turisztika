-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Gép: 127.0.0.1
-- Létrehozás ideje: 2025. Jan 13. 08:42
-- Kiszolgáló verziója: 10.4.32-MariaDB
-- PHP verzió: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Adatbázis: `turisztika`
--

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `esemeny`
--

CREATE TABLE `esemeny` (
  `esemeny_id` smallint(5) UNSIGNED NOT NULL,
  `esemeny_helyszin` varchar(35) NOT NULL,
  `esemeny_datum` datetime NOT NULL,
  `esemeny_tema` varchar(35) NOT NULL,
  `esemeny_resztvevok` mediumint(8) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `jegytipus`
--

CREATE TABLE `jegytipus` (
  `jegytipus_id` tinyint(3) UNSIGNED NOT NULL,
  `jegytipus_megnevezes` varchar(10) NOT NULL,
  `jegytipus_ar` tinyint(3) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `latogato`
--

CREATE TABLE `latogato` (
  `latogato_id` mediumint(8) UNSIGNED NOT NULL,
  `latogato_nev` varchar(35) NOT NULL,
  `latogato_nemzetiseg` varchar(35) NOT NULL,
  `latogato_datum` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `latogato_jegyId` tinyint(3) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `esemeny`
--
ALTER TABLE `esemeny`
  ADD PRIMARY KEY (`esemeny_id`),
  ADD UNIQUE KEY `esemeny_resztvevok` (`esemeny_resztvevok`);

--
-- A tábla indexei `jegytipus`
--
ALTER TABLE `jegytipus`
  ADD PRIMARY KEY (`jegytipus_id`);

--
-- A tábla indexei `latogato`
--
ALTER TABLE `latogato`
  ADD PRIMARY KEY (`latogato_id`),
  ADD UNIQUE KEY `latogato_jegyId` (`latogato_jegyId`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `esemeny`
--
ALTER TABLE `esemeny`
  MODIFY `esemeny_id` smallint(5) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT a táblához `jegytipus`
--
ALTER TABLE `jegytipus`
  MODIFY `jegytipus_id` tinyint(3) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT a táblához `latogato`
--
ALTER TABLE `latogato`
  MODIFY `latogato_id` mediumint(8) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `esemeny`
--
ALTER TABLE `esemeny`
  ADD CONSTRAINT `esemeny_ibfk_1` FOREIGN KEY (`esemeny_resztvevok`) REFERENCES `latogato` (`latogato_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Megkötések a táblához `latogato`
--
ALTER TABLE `latogato`
  ADD CONSTRAINT `latogato_ibfk_1` FOREIGN KEY (`latogato_jegyId`) REFERENCES `jegytipus` (`jegytipus_id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
