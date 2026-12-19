package de.feuerprobe.webseite;

import java.net.URI;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record WebseiteAnfrage(
        @NotBlank(message = "Bitte einen Namen angeben")
        @Size(max = 100, message = "Höchstens 100 Zeichen erlaubt")
        String name,

        @NotBlank(message = "Bitte eine Adresse angeben")
        @Size(max = 500, message = "Höchstens 500 Zeichen erlaubt")
        String url,

        @NotNull(message = "Bitte einen Prüfrhythmus wählen")
        Pruefrhythmus pruefrhythmus,

        @NotBlank(message = "Bitte eine E-Mail-Adresse angeben")
        @Email(message = "Bitte eine gültige E-Mail-Adresse angeben")
        @Size(max = 254)
        String empfaenger,

        @NotNull(message = "Bitte eine Benachrichtigungsregel wählen")
        Benachrichtigung benachrichtigung) {

    @JsonIgnore
    @AssertTrue(message = "Bitte eine gültige HTTP- oder HTTPS-Adresse ohne Zugangsdaten angeben")
    public boolean isAdresseGueltig() {
        if (url == null || url.isBlank()) return true;
        try {
            URI uri = URI.create(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null && uri.getUserInfo() == null
                    && !uri.getRawAuthority().endsWith(":") && uri.getPort() != 0 && uri.getPort() <= 65535;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
