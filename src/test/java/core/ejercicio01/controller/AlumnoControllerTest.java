package core.ejercicio01.controller;

import core.ejercicio01.model.Alumno;
import core.ejercicio01.repository.AlumnoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AlumnoControllerTest {

    private static final String ANA = """
            {"nombre":"Ana","apellidoPaterno":"García","apellidoMaterno":"López","edad":20,"correo":"ana@example.com"}
            """;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlumnoRepository alumnoRepository;

    private Long guardarAna() {
        return alumnoRepository.save(new Alumno(null, "Ana", "García", "López", 20, "ana@example.com", null)).getId();
    }

    @Test
    void creaAlumno() throws Exception {
        mockMvc.perform(post("/api/alumnos").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).content(ANA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nombre").value("Ana"));
    }

    @Test
    void rechazaAlumnoSinNombre() throws Exception {
        mockMvc.perform(post("/api/alumnos").contentType(MediaType.APPLICATION_JSON).content("{\"edad\":20}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void devuelve404SiNoExiste() throws Exception {
        mockMvc.perform(get("/api/alumnos/999999")).andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/alumnos/999999")).andExpect(status().isNotFound());
        mockMvc.perform(put("/api/alumnos/999999").contentType(MediaType.APPLICATION_JSON).content(ANA))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizaUnCampo() throws Exception {
        mockMvc.perform(patch("/api/alumnos/{id}/edad", guardarAna())
                        .contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).content("{\"value\":21}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.edad").value(21));
    }

    @Test
    void rechazaCampoDesconocidoYEdadInvalida() throws Exception {
        Long id = guardarAna();
        mockMvc.perform(patch("/api/alumnos/{id}/otro", id).contentType(MediaType.APPLICATION_JSON).content("{\"value\":\"x\"}"))
                .andExpect(status().isBadRequest());
        mockMvc.perform(patch("/api/alumnos/{id}/edad", id).contentType(MediaType.APPLICATION_JSON).content("{\"value\":\"x\"}"))
                .andExpect(status().isBadRequest());
    }
}
