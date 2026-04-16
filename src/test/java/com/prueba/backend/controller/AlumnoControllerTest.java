package com.prueba.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prueba.backend.dto.alumno.AlumnoRequestDTO;
import com.prueba.backend.dto.alumno.AlumnoResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.service.AlumnoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AlumnoController.class)
@SuppressWarnings("all")
public class AlumnoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AlumnoService alumnoService;

    @Autowired
    private ObjectMapper objectMapper;

    private AlumnoResponseDTO responseDTO;
    private AlumnoRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        requestDTO = new AlumnoRequestDTO();
        requestDTO.setNombre("Carlos");
        requestDTO.setApellido("Díaz");
        requestDTO.setEmail("carlos@email.com");
        requestDTO.setFecha_nacimiento(LocalDate.of(2000, 1, 1));

        responseDTO = new AlumnoResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNombre("Carlos");
        responseDTO.setApellido("Díaz");
        responseDTO.setEmail("carlos@email.com");
        responseDTO.setFecha_nacimiento(LocalDate.of(2000, 1, 1));
    }

    @Test
    @DisplayName("POST /api/alumnos - Debe crear un alumno y devolver 201")
    void crearAlumnoTest() throws Exception {
        when(alumnoService.crearAlumno(any(AlumnoRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Carlos"))
                .andExpect(jsonPath("$.email").value("carlos@email.com"));

        verify(alumnoService).crearAlumno(any(AlumnoRequestDTO.class));
    }

    @Test
    @DisplayName("GET /api/alumnos - Debe listar todos los alumnos y devolver 200")
    void obtenerTodosTest() throws Exception {
        when(alumnoService.obtenerTodos()).thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/alumnos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Carlos"));

        verify(alumnoService).obtenerTodos();
    }

    @Test
    @DisplayName("GET /api/alumnos/{id} - Caso Éxito (200)")
    void obtenerAlumnoPorIdTest() throws Exception {
        when(alumnoService.obtenerAlumno(1L)).thenReturn(responseDTO);

        mockMvc.perform(get("/api/alumnos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Carlos"));

        verify(alumnoService).obtenerAlumno(1L);
    }

    @Test
    @DisplayName("GET /api/alumnos/{id} - Caso Error (404)")
    void obtenerAlumnoNotFoundTest() throws Exception {
        when(alumnoService.obtenerAlumno(99L))
                .thenThrow(new ResourceNotFoundException("Alumno con ID 99 no encontrado"));

        mockMvc.perform(get("/api/alumnos/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensaje").value("Alumno con ID 99 no encontrado"));
    }

    @Test
    @DisplayName("PUT /api/alumnos/{id} - Debe actualizar y devolver 200")
    void actualizarAlumnoTest() throws Exception {
        when(alumnoService.actualizarAlumno(eq(1L), any(AlumnoRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(put("/api/alumnos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Carlos"));

        verify(alumnoService).actualizarAlumno(eq(1L), any(AlumnoRequestDTO.class));
    }

    @Test
    @DisplayName("DELETE /api/alumnos/{id} - Debe eliminar y devolver 204")
    void eliminarAlumnoTest() throws Exception {
        doNothing().when(alumnoService).eliminarAlumno(1L);

        mockMvc.perform(delete("/api/alumnos/1"))
                .andExpect(status().isNoContent());

        verify(alumnoService).eliminarAlumno(1L);
    }

    @Test
    @DisplayName("POST /api/alumnos - Debe rechazar email inválido (400)")
    void crearAlumnoConEmailInvalidoTest() throws Exception {
        requestDTO.setEmail("no-es-email");

        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").exists());
    }

    @Test
    @DisplayName("POST /api/alumnos - Debe rechazar nombre vacío (400)")
    void crearAlumnoSinNombreTest() throws Exception {
        requestDTO.setNombre("");

        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/alumnos - Debe rechazar apellido vacío (400)")
    void crearAlumnoSinApellidoTest() throws Exception {
        requestDTO.setApellido("");

        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/alumnos - Debe rechazar fecha nula (400)")
    void crearAlumnoSinFechaTest() throws Exception {
        requestDTO.setFecha_nacimiento(null);

        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/alumnos/{id} - Debe rechazar email inválido (400)")
    void actualizarAlumnoConEmailInvalidoTest() throws Exception {
        requestDTO.setEmail("email-invalido");

        mockMvc.perform(put("/api/alumnos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
    }
}