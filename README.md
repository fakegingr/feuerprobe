# Feuerprobe

Projekt im Modul Komponentenbasierte Entwicklung (WiSe 2026/27), HTW Berlin. Team: Maria und Angelina.

Feuerprobe soll Webseiten von außen auf technische Fehler und Abmahnrisiken prüfen.
In Woche 1 können wir Webseiten anlegen und auflisten. Das erste Prüfmodul misst
in Chromium die Ladezeit und meldet HTTP-Fehler, Verbindungsfehler und Zeitüberschreitungen.
Es wird im Integrationstest aufgerufen. Die Prüf-Ausführung für registrierte Webseiten folgt in Woche 2.
Zeitplan und Versandregel werden bisher nur gespeichert. Es gibt noch keine Kontentrennung.
Die Umgebung ist für lokale Tests mit Beispieldaten gedacht.

## Start mit Docker Desktop oder Docker Compose v2

Im Projektverzeichnis ausführen. Beim ersten Start werden auch Java, Node und Chromium geladen.

```bash
docker compose up
```

Nach Codeänderungen mit `docker compose up --build -d --wait` neu bauen.
`docker compose down` beendet die Dienste. PostgreSQL behält seine Daten im Volume
`datenbank-daten`. Die Ports müssen lokal frei sein.

| Dienst | Adresse auf dem Rechner |
|---|---|
| Vue-Cockpit mit nginx und API-Proxy | http://localhost:5173 |
| Spring Boot, Status und Swagger UI | http://localhost:8080/api/status und http://localhost:8080/swagger-ui.html |
| PostgreSQL 16 | localhost:5432 |
| Mailpit | http://localhost:8025 und SMTP auf localhost:1025 |
| Testseiten | http://localhost:8081/sauber/ und http://localhost:8081/problematisch/ |

Im Docker-Netz heißen die Testadressen `http://testseiten/sauber/` und
`http://testseiten/problematisch/`. Beide Seiten sind erreichbar. Die zweite bindet
absichtlich Google Fonts und YouTube ein. Beim manuellen Öffnen können diese Dienste kontaktiert werden.

## Webseite anlegen

Das Cockpit sendet dieselben Daten wie dieser Beispielaufruf. GET liefert die neuesten Einträge zuerst.

```bash
curl -fsS http://localhost:5173/api/sites -H 'Content-Type: application/json' \
  -d '{"name":"Demo","url":"http://testseiten/sauber/","pruefrhythmus":"WOECHENTLICH","empfaenger":"demo@example.org","benachrichtigung":"NUR_BEI_PROBLEMEN"}'
curl -fsS http://localhost:5173/api/sites
```

Alle fünf Felder sind beim Anlegen erforderlich. Mögliche Rhythmen sind
`TAEGLICH`, `WOECHENTLICH` und `MONATLICH`. Versandregeln sind `IMMER` und
`NUR_BEI_PROBLEMEN`. Alte Einträge behalten leere Zusatzfelder.

## Lokal mit IntelliJ und Vite

Java 21, Maven und Node 24 verwenden. Zuerst die beiden App-Container stoppen,
falls sie bereits laufen. Dann in getrennten Terminals starten.

```bash
docker compose stop backend frontend
docker compose up -d --wait datenbank testseiten mailpit
(cd backend && mvn spring-boot:run)
# Im zweiten Terminal
(cd frontend && npm ci && npm run dev)
```

## Tests und CI

GitHub Actions baut bei Push und Pull Request beide Anwendungen, startet Compose,
testet die REST-Schnittstelle mit PostgreSQL und führt die JUnit-Tests aus.
Lokal startet der folgende Ablauf auch den optionalen Browsertest.

```bash
docker compose up -d testseiten
cd backend
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium --only-shell"
TESTSEITEN_URL=http://127.0.0.1:8081 PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1 mvn verify
```

Ohne TESTSEITEN_URL überspringt Maven den Browsertest. Dieser öffnet je einen frischen
Kontext mit der Kennung FeuerprobeBot, blockiert externe Anfragen und erwartet zweimal
HTTP 200 sowie HTTP 404 für einen fehlenden Pfad. Die Messung endet beim load-Ereignis,
nach 15 Sekunden bricht das Modul ab. Die Testdauer bildet daher keine reale Ladezeit
mit Drittanbietern ab.

Für spätere Prüfungen gilt ohne Besitznachweis die Beschränkung auf die öffentliche
Startseite. Keine Formulareingaben, Bestellungen oder Lasttests. Die Ergebnisse sind
technische Hinweise und ersetzen keine Rechtsberatung.
