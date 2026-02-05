
# UČILICA – "Clean" projekt bez IntelliJ postavki

Ovaj paket NEMA `.idea/` ni `.iml` datoteke kako bi IntelliJ sam generirao ispravne postavke pri uvozu.

## Uvoz u IntelliJ
1. File → Open… → odaberi folder `UcilicaProjekt_Clean` (gdje vidiš `src/`).
2. Kad pita za SDK, odaberi instalirani JDK (17 ili 21).
3. Ako `src` nije automatski prepoznat, desni klik na `src/main/java` → Mark Directory as → Sources Root.
4. Pokretanje:
   - Konzola: desni klik na `app/Main.java` → Run 'Main.main()'
   - GUI: desni klik na `app/AppSwing.java` → Run 'AppSwing.main()'

## CLI način (macOS/Linux):
    javac -d out $(find src/main/java -name "*.java")
    java -cp out app.Main
    java -cp out app.AppSwing

## CLI način (Windows cmd):
    mkdir out 2>nul
    for /R src\main\java %f in (*.java) do @echo %f >> sources.txt
    javac -d out @sources.txt
    del sources.txt
    java -cp out app.Main
    java -cp out app.AppSwing
