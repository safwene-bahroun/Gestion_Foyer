package tn.esprit.gestion_foyer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:gestionfoyer;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
class GestionFoyerApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void studentCrudEndpointsWork() throws Exception {
        String student = """
                {
                  "nomEtudiant": "Amina",
                  "prenomEtudiant": "Ben Ali",
                  "cin": 12345678,
                  "ecole": "ESPRIT",
                  "dateNaissance": "2002-05-10"
                }
                """;

        String response = mockMvc.perform(post("/api/etudiants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(student))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idEtudiant").isNumber())
                .andExpect(jsonPath("$.nomEtudiant").value("Amina"))
                .andReturn()
                .getResponse()
                .getContentAsString();
        String id = com.jayway.jsonpath.JsonPath.read(response, "$.idEtudiant").toString();

        mockMvc.perform(get("/api/etudiants/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prenomEtudiant").value("Ben Ali"));

        mockMvc.perform(put("/api/etudiants/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(student.replace("Amina", "Ines")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomEtudiant").value("Ines"));

        mockMvc.perform(delete("/api/etudiants/" + id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/etudiants/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void reservationCanBeCreatedWithGeneratedUuid() throws Exception {
        mockMvc.perform(post("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "anneUniversite": "2026-10-31",
                                  "estValide": true,
                                  "etudiants": []
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idReservation").isString())
                .andExpect(jsonPath("$.estValide").value(true));
    }
}
