package de.feuerprobe.webseite;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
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
                        .content("{\"name\":\"Testseite\",\"url\":\"https://example.org\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Testseite"));
    }

    @Test
    void lehntAdresseOhneHttpAb() throws Exception {
        mvc.perform(post("/api/sites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Testseite\",\"url\":\"example.org\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fehler.url").exists());
    }

    @Test
    void listetWebseiten() throws Exception {
        when(repository.findAllByOrderByAngelegtAmDesc()).thenReturn(List.of(new Webseite("A", "https://a.de")));

        mvc.perform(get("/api/sites"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].url").value("https://a.de"));
    }
}
