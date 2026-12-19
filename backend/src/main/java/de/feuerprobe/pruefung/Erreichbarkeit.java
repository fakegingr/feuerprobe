package de.feuerprobe.pruefung;

import java.util.List;
import java.util.concurrent.TimeUnit;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.TimeoutError;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class Erreichbarkeit implements Pruefmodul {
    @Override
    public String name() {
        return "Erreichbarkeit";
    }

    @Override
    public Ergebnis pruefe(PruefKontext kontext) {
        long start = System.nanoTime();
        try {
            Response antwort = kontext.seite().navigate(kontext.url(),
                    new Page.NavigateOptions().setTimeout(15000));
            long dauer = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            if (antwort == null || !antwort.ok()) {
                return fehler(kontext, antwort == null ? "Keine HTTP-Antwort" : "HTTP " + antwort.status());
            }
            return new Ergebnis(name(), Ergebnis.Status.OK, "Seite in " + dauer + " ms geladen",
                    List.of(antwort.url()), "Keine Maßnahme nötig.");
        } catch (TimeoutError ex) {
            return fehler(kontext, "Laden nach 15 Sekunden abgebrochen");
        } catch (PlaywrightException ex) {
            return fehler(kontext, "Seite konnte nicht geladen werden");
        }
    }

    private Ergebnis fehler(PruefKontext kontext, String grund) {
        return new Ergebnis(name(), Ergebnis.Status.KRITISCH, grund, List.of(kontext.url()),
                "Öffnen Sie die Adresse im Browser und prüfen Sie die Adresse und den Serverstatus.");
    }
}
