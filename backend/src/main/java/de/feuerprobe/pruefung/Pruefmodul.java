package de.feuerprobe.pruefung;

/**
 * Schnittstelle für alle Prüfmodule (Plugin-Prinzip).
 * Jede Spring-Komponente, die dieses Interface umsetzt, wird automatisch bei jeder Prüfung ausgeführt.
 * Geplante Module: Datenfluss vor Einwilligung, Erklärungs-Abgleich (KI), Cookie-Banner, HTTPS, Links, Barrierefreiheit.
 */
public interface Pruefmodul {

    /** Anzeigename des Moduls, z. B. "Datenfluss vor Einwilligung". */
    String name();

    /** Führt die Prüfung aus und liefert ein Ergebnis. */
    Ergebnis pruefe(PruefKontext kontext);
}
