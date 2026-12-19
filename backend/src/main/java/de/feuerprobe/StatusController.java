package de.feuerprobe;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Einfacher Lebenszeichen-Endpunkt, damit das Frontend prüfen kann, ob das Backend läuft.
 */
@RestController
@RequestMapping("/api/status")
public class StatusController {

    @GetMapping
    public Map<String, Object> status() {
        return Map.of("dienst", "Feuerprobe", "status", "läuft", "zeit", Instant.now().toString());
    }
}
