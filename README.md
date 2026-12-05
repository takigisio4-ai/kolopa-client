# KOLOPA Client (Fabric)

Klient Fabric do KOLOPA LAUNCHER: menu w grze, moduły HUD, zoom, własny kursor i design KOLOPA.

Obsługiwane wersje gry: **1.21.1, 1.21.11, 26.2, 26.3** (każda ma swój folder `v...`).

## Funkcje

- **Prawy Shift**: menu KOLOPA (w 1.21.x zamyka je też prawy Shift, w 26.x klawisz Esc)
- **C** (trzymaj): zoom, FOV ustawiany w menu
- Moduły: FPS, koordynaty, CPS, klawisze, zegar, pełna jasność, auto-sprint, własny kursor
- Design KOLOPA LAUNCHER w menu gry: logo, przyciski, tła i panorama (motyw Zmierzch)
- Własny kursor: podmień `common/resources/assets/kolopa/cursor.png` (PNG 32x32). Nie działa w 26.3 (SDL)

## Struktura projektu

```
kolopa-client/
├── v1.21.1/  v1.21.11/  v26.2/  v26.3/   kod i konfiguracja Gradle dla danej wersji gry
├── common/                               wspólny kod i zasoby (w tym tekstury designu)
├── common-glfw/                          kod kursora (GLFW)
├── common-26/                            wspólny kod dla 26.x
└── .github/workflows/build.yml           budowanie jarów w GitHub Actions
```

Design leży w `common/resources/assets/minecraft/textures/`. Żeby zmienić wygląd, podmień tam pliki PNG.

## Instalacja ręczna

1. W launcherze wejdź w **Loadery → Fabric**, wybierz wersję gry i kliknij **Zainstaluj**.
2. Pobierz **Fabric API** dla tej samej wersji gry (zakładka **Pluginy** albo Modrinth).
3. Otwórz folder `mods` (**Ustawienia → Foldery gry → Mody**) i wrzuć tam:
   - `kolopa-client-<wersja gry>-<wersja moda>.jar`
   - plik Fabric API
4. Wybierz profil Fabric (`fabric-loader-…`) i kliknij **GRAJ**.

W folderze `mods` trzymaj jar tylko dla jednej wersji gry.

## Budowanie

1. Wrzuć cały projekt do repozytorium na GitHubie.
2. Wejdź w **Actions → build → Run workflow**.
3. Po kilku minutach w sekcji **Artifacts** pobierzesz 4 jary, po jednym na wersję gry.

Wymagania (instaluje je workflow): Java 21 dla 1.21.x, Java 25 dla 26.x oraz odpowiednia wersja Gradle.

## Wydanie dla launchera

Aby launcher mógł pobierać jary:

1. Utwórz wydanie z tagiem, np. `v1.1.0` (**Releases → Draft a new release**).
2. Workflow zbuduje 4 jary i dołączy je do wydania.
3. Launcher szuka plików o nazwach `kolopa-client-<wersja gry>.jar`, więc przed wgraniem własnoręcznie dodanych plików usuń z nazwy numer wersji moda, np. `kolopa-client-26.3-1.1.0.jar` → `kolopa-client-26.3.jar`. Pomiń pliki z końcówką `-sources`.
4. Repozytorium z wydaniem musi być publiczne, bo launcher nie ma tokenu i dla prywatnego dostaje błąd 404.

## Rozwiązywanie problemów

- **Gra się nie uruchamia po dodaniu moda:** sprawdź `logs/latest.log` w głównym folderze gry. Zwykle brakuje Fabric API albo jar jest na złą wersję.
- **Menu pod Shiftem się nie otwiera:** sprawdź, czy jar jest w `mods` i nie ma końcówki `.disabled`, oraz czy wybrany jest profil Fabric.
- **Design się nie pokazuje:** wyślij `logs/latest.log`. Ścieżki tekstur w 26.2 i 26.3 nie były jeszcze sprawdzone w grze.

## Licencja i autor

Autor: KOLOPA.
