package de.feuerprobe.webseite;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import de.feuerprobe.FehlerBehandlung;

@WebMvcTest(WebseiteController.class)
@Import(FehlerBehandlung.class)
class WebseiteControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private WebseiteRepository repository;

    @Test
    void legtGueltigeWebseiteAn() throws Exception {
        when(repository.save(any(Webseite.class))).thenAnswer(a -> a.getArgument(0));

        mvc.perform(post("/api/sites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(anfrage("https://example.org", "test@example.org")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Testseite"))
                .andExpect(jsonPath("$.empfaenger").value("test@example.org"))
                .andExpect(jsonPath("$.pruefrhythmus").value("TAEGLICH"))
                .andExpect(jsonPath("$.benachrichtigung").value("IMMER"));
    }

    private String anfrage(String url, String empfaenger) {
        return """
                {"name":"Testseite", "url":"%s", "pruefrhythmus":"TAEGLICH",
                 "empfaenger":"%s", "benachrichtigung":"IMMER"}
                """.formatted(url, empfaenger);
    }

    @ParameterizedTest
    @ValueSource(strings = {"example.org", "https://:443", "http://host:99999", "https://user:pass@host"})
    void lehntUngueltigeAdresseAb(String url) throws Exception {
        mvc.perform(post("/api/sites").contentType(MediaType.APPLICATION_JSON)
                        .content(anfrage(url, "test@example.org")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fehler.url").exists());
    }

    @Test
    void lehntUngueltigenEmpfaengerAb() throws Exception {
        mvc.perform(post("/api/sites").contentType(MediaType.APPLICATION_JSON)
                        .content(anfrage("https://example.org", "kaputt")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fehler.empfaenger").exists());
    }

    @Test
    void verlangtPruefplanUndRegel() throws Exception {
        mvc.perform(post("/api/sites").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fehler.pruefrhythmus").exists())
                .andExpect(jsonPath("$.fehler.benachrichtigung").exists());
    }

    @Test
    void listetWebseiten() throws Exception {
        when(repository.findAllByOrderByAngelegtAmDesc()).thenReturn(List.of(new Webseite("A", "https://a.de", Pruefrhythmus.TAEGLICH,
                "test@example.org", Benachrichtigung.IMMER)));

        mvc.perform(get("/api/sites"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].url").value("https://a.de"));
    }
}
