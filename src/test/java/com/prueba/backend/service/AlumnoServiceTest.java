package com.prueba.backend.service;

import com.prueba.backend.dto.DTOMapper;
import com.prueba.backend.dto.alumno.AlumnoRequestDTO;
import com.prueba.backend.dto.alumno.AlumnoResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.model.Alumno;
import com.prueba.backend.repository.AlumnoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;

@ExtendWith(MockitoExtension.class)
class AlumnoServiceTest {

    @Mock
    private AlumnoRepository alumnoRepository;

    @Mock
    private DTOMapper dtoMapper;

    @InjectMocks
    private AlumnoService alumnoService;

    private Alumno alumno;
    private AlumnoResponseDTO responseDTO;
    private AlumnoRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        alumno = new Alumno();
        alumno.setId(1L);
        alumno.setNombre("Carlos");
        alumno.setApellido("Díaz");
        alumno.setEmail("carlos@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(2000, 1, 1));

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
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear un alumno")
    void crearAlumnoTest() {

        when(dtoMapper.toAlumnoEntity(any(AlumnoRequestDTO.class))).thenReturn(alumno);
        when(alumnoRepository.save(any(Alumno.class))).thenReturn(alumno);
        when(dtoMapper.toAlumnoResponseDTO(any(Alumno.class))).thenReturn(responseDTO);

        AlumnoResponseDTO resultado = alumnoService.crearAlumno(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        verify(alumnoRepository).save(alumno);
    }

    @Test
    @DisplayName("Requerimiento: Listar todos los alumnos")
    void obtenerTodosTest() {

        when(alumnoRepository.findAll()).thenReturn(List.of(alumno));
        when(dtoMapper.toAlumnoResponseDTOList(anyList())).thenReturn(List.of(responseDTO));

        List<AlumnoResponseDTO> resultados = alumnoService.obtenerTodos();

        assertThat(resultados).hasSize(1);
        verify(alumnoRepository).findAll();
    }

    @Test
    @DisplayName("Requerimiento: Listar todos los alumnos (Lista vacía)")
    void obtenerTodosListaVaciaTest() {

        when(alumnoRepository.findAll()).thenReturn(List.of());
        when(dtoMapper.toAlumnoResponseDTOList(anyList())).thenReturn(List.of());

        List<AlumnoResponseDTO> resultados = alumnoService.obtenerTodos();

        assertThat(resultados).isEmpty();
        verify(alumnoRepository).findAll();
    }

    @Test
    @DisplayName("Requerimiento: Consultar un alumno por id (Caso Éxito)")
    void obtenerAlumnoTest() {

        when(alumnoRepository.findById(1L)).thenReturn(Optional.of(alumno));
        when(dtoMapper.toAlumnoResponseDTO(alumno)).thenReturn(responseDTO);

        AlumnoResponseDTO resultado = alumnoService.obtenerAlumno(1L);

        assertThat(resultado).isNotNull();
        verify(alumnoRepository).findById(1L);
    }

    @Test
    @DisplayName("Requerimiento: Consultar un alumno por id (Caso Error)")
    void obtenerAlumnoNotFoundTest() {

        when(alumnoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> alumnoService.obtenerAlumno(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Alumno con ID 1 no encontrado");
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Actualizar un alumno")
    void actualizarAlumnoTest() {

        when(alumnoRepository.findById(1L)).thenReturn(Optional.of(alumno));
        when(alumnoRepository.save(any(Alumno.class))).thenReturn(alumno);
        when(dtoMapper.toAlumnoResponseDTO(any(Alumno.class))).thenReturn(responseDTO);

        AlumnoResponseDTO resultado = alumnoService.actualizarAlumno(1L, requestDTO);

        assertThat(resultado).isNotNull();
        
        ArgumentCaptor<Alumno> captor = ArgumentCaptor.forClass(Alumno.class);
        verify(alumnoRepository).save(captor.capture());
        Alumno alumnoGuardado = captor.getValue();
        
        assertThat(alumnoGuardado.getNombre()).isEqualTo("Carlos");
        assertThat(alumnoGuardado.getApellido()).isEqualTo("Díaz");
        assertThat(alumnoGuardado.getEmail()).isEqualTo("carlos@email.com");
        assertThat(alumnoGuardado.getFecha_nacimiento()).isEqualTo(LocalDate.of(2000, 1, 1));
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Actualizar Alumno: Debe lanzar excepción si el ID no existe")
    void actualizarAlumnoNotFoundTest() {
        // Arrange
        when(alumnoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> alumnoService.actualizarAlumno(99L, requestDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Alumno con ID 99 no encontrado");

        verify(alumnoRepository, never()).save(any(Alumno.class));
    }

    @Test
    @DisplayName("Requerimiento: Eliminar un alumno")
    void eliminarAlumnoTest() {
        when(alumnoRepository.findById(1L)).thenReturn(Optional.of(alumno));
        doNothing().when(alumnoRepository).deleteById(1L);

        alumnoService.eliminarAlumno(1L);

        verify(alumnoRepository).findById(1L);
        verify(alumnoRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Eliminar Alumno: Debe lanzar excepción si el ID no existe")
    void eliminarAlumnoNotFoundTest() {
        when(alumnoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> alumnoService.eliminarAlumno(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Alumno con ID 99 no encontrado");

        verify(alumnoRepository, never()).deleteById(anyLong());
    }
}