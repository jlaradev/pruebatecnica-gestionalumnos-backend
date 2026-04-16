package com.prueba.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.backend.dto.nota.NotaRequestDTO;
import com.prueba.backend.dto.nota.NotaResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.service.NotaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NotaController.class)
@SuppressWarnings("all")
public class NotaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NotaService notaService;

    @Autowired
    private ObjectMapper objectMapper;

    private NotaResponseDTO responseDTO;
    private NotaRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new NotaRequestDTO();
        requestDTO.setValor(4.5);
        requestDTO.setFecha_registro(LocalDateTime.now());
        requestDTO.setAlumno_id(1L);
        requestDTO.setMateria_id(1L);

        responseDTO = new NotaResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setValor(4.5);
        responseDTO.setFecha_registro(LocalDateTime.now());
        responseDTO.setAlumno_id(1L);
        responseDTO.setMateria_id(1L);
    }

    @Test
    @DisplayName("POST /api/notas - Debe crear una nota y devolver 201")
    void crearNotaTest() throws Exception {
        when(notaService.crearNota(any(NotaRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.valor").value(4.5))
                .andExpect(jsonPath("$.alumno_id").value(1L));

        verify(notaService).crearNota(any(NotaRequestDTO.class));
    }

    @Test
    @DisplayName("GET /api/notas/alumno/{alumnoId} - Debe listar notas del alumno y devolver 200")
    void obtenerNotasPorAlumnoTest() throws Exception {
        when(notaService.obtenerNotasPorAlumno(1L)).thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/notas/alumno/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].valor").value(4.5));

        verify(notaService).obtenerNotasPorAlumno(1L);
    }

    @Test
    @DisplayName("POST /api/notas - Debe rechazar valor fuera de rango (400)")
    void crearNotaConValorInvalidoTest() throws Exception {
        requestDTO.setValor(6.0);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/notas - Debe rechazar valor negativo (400)")
    void crearNotaConValorNegativoTest() throws Exception {
        requestDTO.setValor(-1.0);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/notas - Debe rechazar fecha nula (400)")
    void crearNotaSinFechaTest() throws Exception {
        requestDTO.setFecha_registro(null);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/notas - Debe rechazar alumno_id nulo (400)")
    void crearNotaSinAlumnoIdTest() throws Exception {
        requestDTO.setAlumno_id(null);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/notas - Debe rechazar materia_id nulo (400)")
    void crearNotaSinMateriaIdTest() throws Exception {
        requestDTO.setMateria_id(null);

        mockMvc.perform(post("/api/notas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }
}
