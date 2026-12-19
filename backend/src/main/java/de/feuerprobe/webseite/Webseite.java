package de.feuerprobe.webseite;

import java.time.Instant;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Eine Webseite, die von Feuerprobe geprüft werden soll.
 */
@Entity
public class Webseite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 500)
    private String url;

    @Column(nullable = false)
    private Instant angelegtAm = Instant.now();

    @Enumerated(EnumType.STRING)
    private Pruefrhythmus pruefrhythmus;

    private String empfaenger;

    @Enumerated(EnumType.STRING)
    private Benachrichtigung benachrichtigung;

    public Pruefrhythmus getPruefrhythmus() { return pruefrhythmus; }
    public String getEmpfaenger() { return empfaenger; }
    public Benachrichtigung getBenachrichtigung() { return benachrichtigung; }

    protected Webseite() {
        // für JPA
    }

    public Webseite(String name, String url, Pruefrhythmus pruefrhythmus,
                    String empfaenger, Benachrichtigung benachrichtigung) {
        this.pruefrhythmus = pruefrhythmus;
        this.empfaenger = empfaenger;
        this.benachrichtigung = benachrichtigung;
        this.name = name;
        this.url = url;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getUrl() { return url; }
    public Instant getAngelegtAm() { return angelegtAm; }
}
