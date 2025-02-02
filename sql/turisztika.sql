-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Gép: 127.0.0.1
-- Létrehozás ideje: 2025. Feb 02. 20:06
-- Kiszolgáló verziója: 10.4.32-MariaDB
-- PHP verzió: 8.2.12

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
  `esemeny_datum` date NOT NULL,
  `esemeny_tema` varchar(35) NOT NULL,
  `esemeny_ar` smallint(5) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `jegytipus`
--

CREATE TABLE `jegytipus` (
  `jegytipus_id` tinyint(4) UNSIGNED NOT NULL,
  `jegytipus_megnevezes` varchar(25) NOT NULL,
  `jegytipus_szorzo` float NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

--
-- A tábla adatainak kiíratása `jegytipus`
--

INSERT INTO `jegytipus` (`jegytipus_id`, `jegytipus_megnevezes`, `jegytipus_szorzo`) VALUES
(1, 'GyermekVagyNyugdijas', 0),
(2, 'Diak', 0.5),
(3, 'Felnott', 1),
(4, 'Csoportos', 3.8);

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `latogato`
--

CREATE TABLE `latogato` (
  `latogato_id` mediumint(8) UNSIGNED NOT NULL,
  `latogato_nev` varchar(35) NOT NULL,
  `latogato_nemzetiseg` varchar(35) NOT NULL,
  `latogato_datum` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `esemeny_id` smallint(5) UNSIGNED NOT NULL,
  `jegytipus_id` tinyint(4) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_hungarian_ci;

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `esemeny`
--
ALTER TABLE `esemeny`
  ADD PRIMARY KEY (`esemeny_id`);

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
  ADD KEY `esemeny_id` (`esemeny_id`,`jegytipus_id`),
  ADD KEY `jegytipus_id` (`jegytipus_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `esemeny`
--
ALTER TABLE `esemeny`
  MODIFY `esemeny_id` smallint(5) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT a táblához `jegytipus`
--
ALTER TABLE `jegytipus`
  MODIFY `jegytipus_id` tinyint(4) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT a táblához `latogato`
--
ALTER TABLE `latogato`
  MODIFY `latogato_id` mediumint(8) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `latogato`
--
ALTER TABLE `latogato`
  ADD CONSTRAINT `latogato_ibfk_1` FOREIGN KEY (`esemeny_id`) REFERENCES `esemeny` (`esemeny_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `latogato_ibfk_2` FOREIGN KEY (`jegytipus_id`) REFERENCES `jegytipus` (`jegytipus_id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
