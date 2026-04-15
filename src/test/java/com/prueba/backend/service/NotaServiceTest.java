package com.prueba.backend.service;

import com.prueba.backend.dto.DTOMapper;
import com.prueba.backend.dto.nota.NotaRequestDTO;
import com.prueba.backend.dto.nota.NotaResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.model.Alumno;
import com.prueba.backend.model.Materia;
import com.prueba.backend.model.Nota;
import com.prueba.backend.repository.AlumnoRepository;
import com.prueba.backend.repository.MateriaRepository;
import com.prueba.backend.repository.NotaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotaServiceTest {

    @Mock
    private NotaRepository notaRepository;

    @Mock
    private AlumnoRepository alumnoRepository;

    @Mock
    private MateriaRepository materiaRepository;

    @Mock
    private DTOMapper dtoMapper;

    @InjectMocks
    private NotaService notaService;

    private Nota nota;
    private NotaResponseDTO responseDTO;
    private NotaRequestDTO requestDTO;
    private Alumno alumno;
    private Materia materia;

    @BeforeEach
    void setUp() {
        alumno = new Alumno();
        alumno.setId(1L);
        alumno.setNombre("Carlos");
        alumno.setApellido("Díaz");
        alumno.setEmail("carlos@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(2000, 1, 1));

        materia = new Materia();
        materia.setId(1L);
        materia.setNombre("Matemáticas");
        materia.setCodigo("MAT001");
        materia.setCreditos(4);

        nota = new Nota();
        nota.setId(1L);
        nota.setAlumno(alumno);
        nota.setMateria(materia);
        nota.setValor(4.5);
        nota.setFecha_registro(LocalDateTime.now());

        requestDTO = new NotaRequestDTO();
        requestDTO.setAlumno_id(1L);
        requestDTO.setMateria_id(1L);
        requestDTO.setValor(4.5);
        requestDTO.setFecha_registro(LocalDateTime.now());

        responseDTO = new NotaResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setAlumno_id(1L);
        responseDTO.setMateria_id(1L);
        responseDTO.setValor(4.5);
        responseDTO.setFecha_registro(LocalDateTime.now());
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear una nota")
    void crearNotaTest() {

        when(alumnoRepository.findById(1L)).thenReturn(Optional.of(alumno));
        when(materiaRepository.findById(1L)).thenReturn(Optional.of(materia));
        when(dtoMapper.toNotaEntity(any(NotaRequestDTO.class))).thenReturn(nota);
        when(notaRepository.save(any(Nota.class))).thenReturn(nota);
        when(dtoMapper.toNotaResponseDTO(any(Nota.class))).thenReturn(responseDTO);

        NotaResponseDTO resultado = notaService.crearNota(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        verify(alumnoRepository).findById(1L);
        verify(materiaRepository).findById(1L);
        verify(notaRepository).save(nota);
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear una nota (Alumno no encontrado)")
    void crearNotaAlumnoNotFoundTest() {

        when(alumnoRepository.findById(99L)).thenReturn(Optional.empty());

        requestDTO.setAlumno_id(99L);

        assertThatThrownBy(() -> notaService.crearNota(requestDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Alumno con ID 99 no encontrado");

        verify(alumnoRepository).findById(99L);
        verify(materiaRepository, never()).findById(anyLong());
        verify(notaRepository, never()).save(any(Nota.class));
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear una nota (Materia no encontrada)")
    void crearNotaMateriaNotFoundTest() {

        when(alumnoRepository.findById(1L)).thenReturn(Optional.of(alumno));
        when(materiaRepository.findById(99L)).thenReturn(Optional.empty());

        requestDTO.setMateria_id(99L);

        assertThatThrownBy(() -> notaService.crearNota(requestDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Materia con ID 99 no encontrada");

        verify(alumnoRepository).findById(1L);
        verify(materiaRepository).findById(99L);
        verify(notaRepository, never()).save(any(Nota.class));
    }

    @Test
    @DisplayName("Requerimiento: Obtener notas por alumno")
    void obtenerNotasPorAlumnoTest() {

        when(notaRepository.findByAlumnoId(1L)).thenReturn(List.of(nota));
        when(dtoMapper.toNotaResponseDTOList(anyList())).thenReturn(List.of(responseDTO));

        List<NotaResponseDTO> resultados = notaService.obtenerNotasPorAlumno(1L);

        assertThat(resultados).hasSize(1);
        verify(notaRepository).findByAlumnoId(1L);
    }

    @Test
    @DisplayName("Requerimiento: Obtener notas por alumno (Lista vacía)")
    void obtenerNotasPorAlumnoListaVaciaTest() {

        when(notaRepository.findByAlumnoId(1L)).thenReturn(List.of());
        when(dtoMapper.toNotaResponseDTOList(anyList())).thenReturn(List.of());

        List<NotaResponseDTO> resultados = notaService.obtenerNotasPorAlumno(1L);

        assertThat(resultados).isEmpty();
        verify(notaRepository).findByAlumnoId(1L);
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear una nota (Alumno y Materia no encontrados)")
    void crearNotaAlumnoAndMateriaBothNotFoundTest() {
        when(alumnoRepository.findById(99L)).thenReturn(Optional.empty());

        requestDTO.setAlumno_id(99L);
        requestDTO.setMateria_id(99L);

        assertThatThrownBy(() -> notaService.crearNota(requestDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Alumno con ID 99 no encontrado");

        verify(alumnoRepository).findById(99L);
        verify(materiaRepository, never()).findById(anyLong());
        verify(notaRepository, never()).save(any(Nota.class));
    }
}
