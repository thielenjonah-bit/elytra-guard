# ElytraGuard

Eigenständige Fabric-Mod für Minecraft 1.21.11.

## Funktionen
- Verhindert das Droppen von Elytras (auch über den Creative-Drop-Pfad).
- Verhindert, dass Elytras auf Armor Stands platziert werden.
- Das normale Anziehen und Ausziehen der Elytra bleibt möglich.
- Menü mit einstellbaren Schutzfunktionen.
- Menü-Taste ist unter **Optionen → Steuerung → Tastenbelegung → ElytraGuard** änderbar.
- Einstellungen werden in `config/elytraguard.properties` gespeichert.

## Bauen
Voraussetzungen: Java 21 oder neuer und Gradle.

Im Projektordner ausführen:

```bat
gradle clean build
```

Die Mod-JAR liegt danach in:

`build/libs/elytraguard-1.0.0.jar`

Lege die JAR in den `mods`-Ordner deiner Fabric-Installation.

## Hinweis
Der Schutz wird auf der Seite ausgeführt, auf der diese Mod installiert ist. Für verlässlichen Schutz auf einem Multiplayer-Server sollte ElytraGuard auch serverseitig installiert sein. Auf fremden Servern kann der Server eigene Regeln oder Plugins haben.
