<!-- Копия. Источник: agent-rules/profiles/nergan/tree/minecraft/mods/ports/serene-seasons-better-winter-port-mod/AGENTS.md. Правь источник, затем запусти `ws sync`. -->
# Serene Seasons Better Winter — инструкции для AI-агентов

Порт Fabric и NeoForge 1.21.1 мода Maeiro. Лицензия GPL-3.0-only, её не менять и не закрывать код. Идентификатор `serenebetterwinter` общий. Общие правила — `../../AGENTS.md`.

NeoForge собирается отдельно: `gradle -p neoforge build`. Общий код в `src/`, вход Fabric остаётся в `WinterMod.kt` и в сборку NeoForge не входит. NeoForge 21.1.228, как у сборки Aeronautics. Клиент и сервер NeoForge ещё не запускались: `build` проходит.

Идентификатор мода `serenebetterwinter`: в идентификаторе нет подчёркиваний. У оригинала был `serene_better_winter`.

Сезон читается отражением `SeasonHelper.getSeasonState`, без зависимости компиляции на jar Serene Seasons. Миксины Java и написаны официальными именами Mojmap, поэтому один и тот же файл идёт и в Fabric, и в NeoForge. В Kotlin их не переписывать.

Embeddium и LOD Distant Horizons в этот порт не входят: у Embeddium нет Fabric, а миксин оригинала целится в Forge-классы Distant Horizons. Скрытие листа идёт через `getRenderShape`, снег и подвесы — через `ModelBlockRenderer.tesselateBlock`.

Сборка — Gradle 8.11, JDK 21. McnCDN нет.

## Поиск готового

Поиск готового: `ws scout help`.

## Modrinth

На Modrinth у каждой пары версии Minecraft и загрузчика одна версия: самая новая. Релиз снимает прежние версии этого слота и ставит на их место текущий jar.

## Craft Anything

См. `agent-rules/profiles/nergan/skills/craft-anything/SKILL.md`.

Порт Fabric 1.21.1 уже есть. Лицензия GPL-3.0-only: код не закрывать и лицензию не менять. Сезон читается отражением `SeasonHelper.getSeasonState`, без компиляции о jar. Deep выключен, jar оригинала заново не вскрывать. Идентификатор остаётся `serenebetterwinter`.
