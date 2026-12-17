4xstro Essentials - Fabric 1.21.11

BAUEN
1. Ordner in IntelliJ IDEA oeffnen (JDK 21), Gradle importieren lassen.
   Falls kein gradlew vorhanden ist: im Ordner "gradle wrapper --gradle-version 9.2.1" ausfuehren
   (oder auf fabricmc.net/develop ein leeres Template erzeugen und die gradle/-Ordner + gradlew kopieren).
2. ./gradlew build
3. Die Jar liegt dann in build/libs/ (nimm die ohne "-sources").
4. Jar + Fabric API in den mods-Ordner deines NoRisk-Profils.

TASTEN (im Spiel aenderbar)
- Rechte Shift: Menue
- V: /invsee auf den Spieler im Fadenkreuz

BAUEN MIT GITHUB (ohne JDK/IntelliJ)
1. Auf github.com ein neues Repository erstellen.
2. Den INHALT des Ordners x4stro-essentials hochladen (Add file > Upload files),
   inklusive des versteckten Ordners .github.
3. Tab "Actions" > Workflow "build" abwarten (ca. 2-3 Minuten).
4. Auf den fertigen Lauf klicken, unten bei "Artifacts" x4stro-essentials-jar herunterladen,
   entpacken -> die .jar in den Mods-Ordner / in den Launcher.
