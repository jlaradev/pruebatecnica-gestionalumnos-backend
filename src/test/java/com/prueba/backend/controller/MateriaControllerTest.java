package com.prueba.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.backend.dto.materia.MateriaRequestDTO;
import com.prueba.backend.dto.materia.MateriaResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.service.MateriaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MateriaController.class)
@SuppressWarnings("all")
public class MateriaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MateriaService materiaService;

    @Autowired
    private ObjectMapper objectMapper;

    private MateriaResponseDTO responseDTO;
    private MateriaRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new MateriaRequestDTO();
        requestDTO.setNombre("Programación");
        requestDTO.setCodigo("PROG101");
        requestDTO.setCreditos(4);

        responseDTO = new MateriaResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNombre("Programación");
        responseDTO.setCodigo("PROG101");
        responseDTO.setCreditos(4);
    }

    @Test
    @DisplayName("POST /api/materias - Debe crear una materia y devolver 201")
    void crearMateriaTest() throws Exception {
        when(materiaService.crearMateria(any(MateriaRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/materias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Programación"))
                .andExpect(jsonPath("$.codigo").value("PROG101"));

        verify(materiaService).crearMateria(any(MateriaRequestDTO.class));
    }

    @Test
    @DisplayName("GET /api/materias - Debe listar todas las materias y devolver 200")
    void obtenerTodosTest() throws Exception {
        when(materiaService.obtenerTodos()).thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/materias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Programación"));

        verify(materiaService).obtenerTodos();
    }

    @Test
    @DisplayName("GET /api/materias/{id} - Caso Éxito (200)")
    void obtenerMateriaPorIdTest() throws Exception {
        when(materiaService.obtenerMateria(1L)).thenReturn(responseDTO);

        mockMvc.perform(get("/api/materias/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Programación"));

        verify(materiaService).obtenerMateria(1L);
    }

    @Test
    @DisplayName("GET /api/materias/{id} - Caso Error (404)")
    void obtenerMateriaNotFoundTest() throws Exception {
        when(materiaService.obtenerMateria(99L))
                .thenThrow(new ResourceNotFoundException("Materia con ID 99 no encontrada"));

        mockMvc.perform(get("/api/materias/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensaje").value("Materia con ID 99 no encontrada"));
    }

    @Test
    @DisplayName("PUT /api/materias/{id} - Debe actualizar y devolver 200")
    void actualizarMateriaTest() throws Exception {
        when(materiaService.actualizarMateria(eq(1L), any(MateriaRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(put("/api/materias/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Programación"));

        verify(materiaService).actualizarMateria(eq(1L), any(MateriaRequestDTO.class));
    }

    @Test
    @DisplayName("DELETE /api/materias/{id} - Debe eliminar y devolver 204")
    void eliminarMateriaTest() throws Exception {
        doNothing().when(materiaService).eliminarMateria(1L);

        mockMvc.perform(delete("/api/materias/1"))
                .andExpect(status().isNoContent());

        verify(materiaService).eliminarMateria(1L);
    }

    @Test
    @DisplayName("POST /api/materias - Debe rechazar nombre vacío (400)")
    void crearMateriaSinNombreTest() throws Exception {
        requestDTO.setNombre("");

        mockMvc.perform(post("/api/materias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/materias - Debe rechazar código vacío (400)")
    void crearMateriaSinCodigoTest() throws Exception {
        requestDTO.setCodigo("");

        mockMvc.perform(post("/api/materias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/materias - Debe rechazar créditos nulo (400)")
    void crearMateriaSinCreditosTest() throws Exception {
        requestDTO.setCreditos(null);

        mockMvc.perform(post("/api/materias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/materias/{id} - Debe rechazar nombre vacío (400)")
    void actualizarMateriaSinNombreTest() throws Exception {
        requestDTO.setNombre("");

        mockMvc.perform(put("/api/materias/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }
}
