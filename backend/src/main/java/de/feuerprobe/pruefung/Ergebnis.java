package de.feuerprobe.pruefung;

import java.util.List;

/**
 * Ergebnis eines Prüfmoduls.
 *
 * @param modul       Name des Moduls
 * @param status      Ampel: OK, WARNUNG oder KRITISCH
 * @param titel       kurze Zusammenfassung für Nicht-Techniker
 * @param fundstellen konkrete Fundstellen, z. B. "fonts.googleapis.com"
 * @param empfehlung  was der Besitzer tun kann
 */
public record Ergebnis(String modul, Status status, String titel, List<String> fundstellen, String empfehlung) {

    public enum Status { OK, WARNUNG, KRITISCH }
}
