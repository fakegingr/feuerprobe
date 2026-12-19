package de.feuerprobe.pruefung;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

class ErreichbarkeitTest {
    @Test
    @EnabledIfEnvironmentVariable(named = "TESTSEITEN_URL", matches = ".+")
    void prueftBeideStartseitenUndFehlendenPfad() {
        String basis = System.getenv("TESTSEITEN_URL");
        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch()) {
            for (String pfad : new String[]{"/sauber/", "/problematisch/", "/fehlt"}) {
                try (BrowserContext browserKontext = browser.newContext(
                        new Browser.NewContextOptions().setUserAgent("FeuerprobeBot"))) {
                    browserKontext.route("**/*", route -> {
                        if (route.request().url().startsWith(basis + "/")) route.resume();
                        else route.abort();
                    });
                    Ergebnis ergebnis = new Erreichbarkeit().pruefe(
                            new PruefKontext(basis + pfad, browserKontext.newPage()));
                    if (pfad.equals("/fehlt")) {
                        assertEquals(Ergebnis.Status.KRITISCH, ergebnis.status());
                        assertEquals("HTTP 404", ergebnis.titel());
                    } else {
                        assertEquals(Ergebnis.Status.OK, ergebnis.status(), ergebnis.titel());
                        assertTrue(ergebnis.titel().contains(" ms"));
                    }
                }
            }
        }
    }
}
