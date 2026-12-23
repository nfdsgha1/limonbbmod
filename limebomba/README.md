# LimeBomba - Minecraft 1.21.4 Fabric Mod

## Jak zbudować JAR

1. Zainstaluj Java 21
2. W folderze projektu odpal:
   ```
   ./gradlew build
   ```
3. Gotowy plik znajdziesz w:
   `build/libs/limebomba-1.0.0.jar`

## Funkcje
- Przy starcie gry pokazuje limonkowy ekran licencji (jeśli nie ma klucza)
- Klawisz **J** otwiera ekran licencji
- Format klucza: `LIME-XXXXX-XXXXX-XXXXX-XXXXX`
- Licencja zapisuje się w `config/limebomba_license.txt` i zostaje po restarcie
