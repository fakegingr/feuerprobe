package de.feuerprobe;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Wandelt Validierungsfehler in eine verständliche Antwort um: { "fehler": { "feld": "Meldung" } }.
 */
@RestControllerAdvice
public class FehlerBehandlung {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> validierung(MethodArgumentNotValidException ex) {
        Map<String, String> felder = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(f -> felder.putIfAbsent("adresseGueltig".equals(f.getField()) ? "url" : f.getField(), f.getDefaultMessage()));
        return Map.of("fehler", felder);
    }
}
