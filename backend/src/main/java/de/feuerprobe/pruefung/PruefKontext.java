package de.feuerprobe.pruefung;

import com.microsoft.playwright.Page;

/** Die aufrufende Komponente stellt eine frische Browserseite bereit und schließt sie nach dem Lauf. */
public record PruefKontext(String url, Page seite) {
}
