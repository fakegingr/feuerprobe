# Feuerprobe

Feuerprobe prüft Webseiten automatisch von außen auf Abmahn-Risiken und technische Fehler und schickt dem Besitzer einen verständlichen Report. Kern ist der Abgleich: **Was lädt die Seite wirklich, und passt das zur Datenschutzerklärung?**

Projekt im Modul Komponentenbasierte Entwicklung (WiSe 2026/27), HTW Berlin. Team: Maria, Angelina.

> 📄 **Ausführliche Projektbeschreibung:** [docs/Projektidee-Feuerprobe.pdf](docs/Projektidee-Feuerprobe.pdf)
> Darin stehen Problem, Architektur, Komponenten, Technologie-Stack mit Begründung, Funktionsumfang, rechtliche Grenzen und die Planung.

## Aufbau

```
feuerprobe/
├── backend/        Spring Boot 3 (Java 21): REST-API, Prüfmodule, Datenbankzugriff
├── frontend/       Vue.js 3 + TypeScript (Vite): Cockpit
├── testseiten/     zwei eigene Testseiten („sauber“ und „problematisch“)
├── docs/           Projektbeschreibung
└── docker-compose.yml   PostgreSQL und Testseiten für die Entwicklung
```

| Komponente | Technik | Aufgabe |
|---|---|---|
| Cockpit | Vue.js 3, TypeScript, Vite | Webseiten anlegen, Prüfung starten, Ergebnisse ansehen |
| REST-Schnittstelle | Spring Web, Bean Validation, springdoc-openapi | Vertrag zwischen Frontend und Backend, serverseitige Validierung |
| Prüfmodule | Interface `Pruefmodul` | Jede Prüfung ist ein eigenes Modul (Plugin-Prinzip) |
| Datenbank | PostgreSQL, Spring Data JPA | Webseiten, Prüfungen, Ergebnisse |
| Testseiten | nginx | Reproduzierbare Demo ohne fremde Webseiten |

## Voraussetzungen

- Java 21 (in IntelliJ: *File → Project Structure → SDK*)
- Maven (in IntelliJ eingebaut)
- Node.js 20 oder neuer
- Docker Desktop

## Starten

**1. Datenbank und Testseiten**

```bash
docker compose up -d
```

- Testseite sauber: http://localhost:8081/sauber/
- Testseite problematisch: http://localhost:8081/problematisch/

**2. Backend** (in IntelliJ `FeuerprobeApplication` starten oder im Terminal):

```bash
cd backend
mvn spring-boot:run
```

- Status: http://localhost:8080/api/status
- OpenAPI / Swagger UI: http://localhost:8080/swagger-ui.html

**3. Frontend**

```bash
cd frontend
npm install
npm run dev
```

- Cockpit: http://localhost:5173

**Tests**

```bash
cd backend && mvn test
```

## REST-Schnittstelle (Stand jetzt)

| Methode | Pfad | Beschreibung |
|---|---|---|
| GET | `/api/status` | Lebenszeichen des Backends |
| GET | `/api/sites` | Alle Webseiten auflisten |
| POST | `/api/sites` | Webseite anlegen (`name`, `url`), wird serverseitig validiert |

## Stand

- [x] Projektstruktur mit Backend, Frontend, Testseiten und Docker Compose
- [x] Webseiten anlegen und auflisten (REST + Validierung + Datenbank)
- [x] OpenAPI-Beschreibung mit Swagger UI
- [x] Schnittstelle `Pruefmodul` mit `PruefKontext` und `Ergebnis`
- [x] Cockpit mit Formular, Liste und Verbindungsanzeige
- [ ] Prüf-Ausführung mit Playwright
- [ ] Modul „Datenfluss vor Einwilligung“
- [ ] Modul „Erklärungs-Abgleich“
- [ ] Ergebnisansicht mit Ampel
- [ ] GitHub Actions für Build und Tests

## Hinweise zu fremden Webseiten

Für Demos und Tests nutzen wir nur die eigenen Testseiten. Im fertigen Produkt werden nur Webseiten geprüft, deren Besitzer das selbst nachgewiesen hat. Feuerprobe gibt technische Hinweise, keine Rechtsberatung.
