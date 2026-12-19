package de.feuerprobe.webseite;

import java.time.Instant;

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

    protected Webseite() {
        // für JPA
    }

    public Webseite(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getUrl() { return url; }
    public Instant getAngelegtAm() { return angelegtAm; }
}
