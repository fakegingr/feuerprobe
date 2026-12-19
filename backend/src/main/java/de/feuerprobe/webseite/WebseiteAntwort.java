package de.feuerprobe.webseite;

import java.time.Instant;

/**
 * Was das Backend über eine Webseite nach außen gibt.
 */
public record WebseiteAntwort(Long id, String name, String url, Instant angelegtAm,
                              Pruefrhythmus pruefrhythmus, String empfaenger, Benachrichtigung benachrichtigung) {

    static WebseiteAntwort aus(Webseite w) {
        return new WebseiteAntwort(w.getId(), w.getName(), w.getUrl(), w.getAngelegtAm(),
                w.getPruefrhythmus(), w.getEmpfaenger(), w.getBenachrichtigung());
    }
}
