package de.feuerprobe.webseite;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * REST-Schnittstelle für Webseiten. Beschrieben per OpenAPI unter /swagger-ui.html.
 */
@RestController
@RequestMapping("/api/sites")
@Tag(name = "Webseiten", description = "Webseiten anlegen und auflisten")
public class WebseiteController {

    private final WebseiteRepository repository;

    public WebseiteController(WebseiteRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    @Operation(summary = "Alle Webseiten auflisten, neueste zuerst")
    public List<WebseiteAntwort> alle() {
        return repository.findAllByOrderByAngelegtAmDesc().stream().map(WebseiteAntwort::aus).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Neue Webseite anlegen")
    public WebseiteAntwort anlegen(@Valid @RequestBody WebseiteAnfrage anfrage) {
        Webseite gespeichert = repository.save(new Webseite(anfrage.name().trim(), anfrage.url(),
                anfrage.pruefrhythmus(), anfrage.empfaenger().trim(), anfrage.benachrichtigung()));
        return WebseiteAntwort.aus(gespeichert);
    }
}
