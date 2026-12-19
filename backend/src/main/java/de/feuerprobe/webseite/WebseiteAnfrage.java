package de.feuerprobe.webseite;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Eingabe zum Anlegen einer Webseite. Wird serverseitig validiert.
 */
public record WebseiteAnfrage(
        @NotBlank(message = "Bitte einen Namen angeben")
        @Size(max = 100, message = "Der Name darf höchstens 100 Zeichen lang sein")
        String name,

        @NotBlank(message = "Bitte eine Adresse angeben")
        @Size(max = 500, message = "Die Adresse darf höchstens 500 Zeichen lang sein")
        @Pattern(regexp = "^https?://[^\\s/$.?#][^\\s]*$", message = "Die Adresse muss mit http:// oder https:// beginnen")
        String url) {
}
