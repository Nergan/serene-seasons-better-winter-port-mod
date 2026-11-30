# Serene Seasons Better Winter

**[English](README.md)** · **[Русский](README.ru.md)**

Порт [Serene Seasons Better Winter](https://github.com/Maeiro/Serene-Seasons-Better-Winter) (Maeiro, GPL-3.0-only) на Fabric и NeoForge **1.21.1**. Оригинал — Forge 1.20.1. Идентификатор мода остаётся `serenebetterwinter`.

Лиственные кроны пропадают поздней осенью и зимой. Ель и всё, в чьём имени есть jungle, остаётся. Снег на скрытом листе не рисуется. Мелочь, которая висит под скрытым листом, например яблоко или кокон, тоже не рисуется. При `pass_through_hidden_blocks` (по умолчанию true) у этих листьев и снега на них нет коллизии, и они перестают перекрывать свет.

`config/serenebetterwinter-common.toml` задаёт подсезоны. По умолчанию `LATE_AUTUMN, EARLY_WINTER, MID_WINTER, LATE_WINTER`. Файл читают и клиент, и сервер. Сетевого пакета нет: выделенный сервер и клиенты читают каждый свою копию, и умолчания совпадают.

У Embeddium нет сборки Fabric, поэтому этот путь рендера в порт не вошёл. Скрытие листьев в LOD Distant Horizons тоже не вошло. Для ванильного рендера листья невидимы, в том числе когда Sodium спрашивает форму отрисовки блока. Сезонные цвета LOD — это другой мод, Serene Seasons x Distant Horizons.

Для Fabric нужны [Serene Seasons](https://modrinth.com/mod/serene-seasons) Fabric 1.21.1 и его [GlitchCore](https://modrinth.com/mod/glitchcore), Fabric API и Fabric Language Kotlin. Релиз Fabric на GitHub содержит эти jar. Для NeoForge нужны Serene Seasons NeoForge и Kotlin for Forge 5.8 или новее; в NeoForge-jar их нет. Мод ставится и на клиент, и на сервер. NeoForge — 21.1.228 или новее.

## Сборка

JDK 21 и Gradle 8.11 из этого каталога: `gradle build --stacktrace`.
