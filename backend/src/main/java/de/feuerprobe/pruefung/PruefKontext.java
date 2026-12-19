package de.feuerprobe.pruefung;

import java.util.List;

/**
 * Alles, was ein Prüfmodul über die geprüfte Seite wissen muss.
 * Wird von der Prüf-Ausführung (Playwright) einmal pro Prüfung befüllt.
 *
 * @param url            geprüfte Adresse
 * @param anfragen       alle Netzwerk-Anfragen, die die Seite vor jeder Einwilligung gestellt hat
 * @param erklaerungText Text der Datenschutzerklärung (kann leer sein, wenn keine gefunden wurde)
 */
public record PruefKontext(String url, List<String> anfragen, String erklaerungText) {
}
