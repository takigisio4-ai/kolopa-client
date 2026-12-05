# KOLOPA Client (Fabric)

Wersje: **1.21.1, 1.21.11, 26.2, 26.3** (kazda w swoim folderze `v...`).

- **Prawy Shift** - menu KOLOPA (w 1.21.x zamyka je tez prawy Shift, w 26.x klawisz Esc)
- **C** (trzymaj) - zoom, FOV ustawiany w menu
- Moduly: FPS, koordynaty, CPS, klawisze, zegar, pelna jasnosc, auto-sprint, wlasny kursor
- Wlasny kursor: podmien `common/resources/assets/kolopa/cursor.png` (PNG 32x32). Nie dziala w 26.3 (SDL).

## Budowanie i wydanie
Wrzuc caly projekt do repo na GitHubie. **Actions -> build** zbuduje 4 pliki jar
(po jednym na wersje) do pobrania w Artifacts. Wrzuc wlasciwy jar do `mods`
razem z Fabric Loader i Fabric API tej samej wersji gry.

Aby launcher mogl pobrac jary: utworz tag `v1.0.0` (Releases -> Draft new release -> tag v1.0.0).
Workflow zbuduje 4 jary i dolaczy je do wydania jako `kolopa-client-<wersja>.jar`.

## Design KOLOPA LAUNCHER w grze (od 1.1.0)
Mod zawiera design launchera (motyw Zmierzch: logo KOLOPA, pomaranczowe przyciski, fioletowa panorama, tla menu).
Pliki sa w `common/resources/assets/minecraft/textures/` i laduja sie razem z modem (Fabric dolacza assety moda
do gry), wiec dzialaja bez osobnej paczki zasobow. Aby zmienic wyglad, podmien tam pliki PNG.
