package br.com.ted.centro;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Testes dos endpoints do ms-centro-academico (o Eureka fica desligado nos testes). */
@SpringBootTest(properties = "eureka.client.enabled=false")
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CentroAcademicoControllerTest {

    @Autowired
    private MockMvc mvc;

    private static final String NOVO = """
            {"sigla":"ESC","nome":"Escola de Saúde","email":"esc@ucsal.br","telefone":"(71) 1111-1111",
             "ies":{"id":1},"coordenadorId":null,"coordenador":null}
            """;

    @Test
    void cargaInicialTemCcet() throws Exception {
        mvc.perform(get("/api/admin/centros"))
                .andExpect(jsonPath("$[0].sigla").value("CCET"))
                .andExpect(jsonPath("$[0].iesId").value(1))
                .andExpect(jsonPath("$[0].coordenadorId").value(1));
    }

    @Test
    void cadastraNoFormatoDoFrontSemCoordenador() throws Exception {
        mvc.perform(post("/api/admin/centros").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO.replace("\"coordenadorId\":null", "\"coordenadorId\":2")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.iesId").value(1))
                .andExpect(jsonPath("$.coordenadorId").doesNotExist())
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void semIesDa400() throws Exception {
        mvc.perform(post("/api/admin/centros").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO.replace("\"ies\":{\"id\":1},", "")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("Informe a IES"));
    }

    @Test
    void docenteQueJaCoordenaOutroCentroDa400() throws Exception {
        mvc.perform(post("/api/admin/centros").contentType(MediaType.APPLICATION_JSON).content(NOVO));
        mvc.perform(put("/api/admin/centros/2").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO.replace("\"coordenador\":null", "\"coordenador\":{\"id\":1}")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem").value("Este docente já coordena outro centro acadêmico"));
    }

    @Test
    void editaEscolhendoCoordenador() throws Exception {
        mvc.perform(put("/api/admin/centros/1").contentType(MediaType.APPLICATION_JSON)
                        .content(NOVO.replace("\"coordenador\":null", "\"coordenador\":{\"id\":2}")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.coordenadorId").value(2))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void internosPorIdEPorIes() throws Exception {
        mvc.perform(get("/interno/centros/1")).andExpect(jsonPath("$.sigla").value("CCET"));
        mvc.perform(get("/interno/centros/9"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensagem").value("Centro acadêmico não encontrado"));
        mvc.perform(get("/interno/centros?iesId=1")).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(get("/interno/centros?iesId=5")).andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void inativaReativaEExclui() throws Exception {
        mvc.perform(patch("/api/admin/centros/1/inativar")).andExpect(jsonPath("$.status").value("INATIVO"));
        mvc.perform(patch("/api/admin/centros/1/reativar")).andExpect(jsonPath("$.status").value("ATIVO"));
        mvc.perform(delete("/api/admin/centros/1")).andExpect(status().isOk());
        mvc.perform(get("/api/admin/centros")).andExpect(jsonPath("$.length()").value(0));
    }
}
