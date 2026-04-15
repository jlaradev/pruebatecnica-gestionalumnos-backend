package com.prueba.backend.service;

import com.prueba.backend.dto.DTOMapper;
import com.prueba.backend.dto.materia.MateriaRequestDTO;
import com.prueba.backend.dto.materia.MateriaResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.model.Materia;
import com.prueba.backend.repository.MateriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
class MateriaServiceTest {

    @Mock
    private MateriaRepository materiaRepository;

    @Mock
    private DTOMapper dtoMapper;

    @InjectMocks
    private MateriaService materiaService;

    private Materia materia;
    private MateriaResponseDTO responseDTO;
    private MateriaRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        materia = new Materia();
        materia.setId(1L);
        materia.setNombre("Matemáticas");
        materia.setCodigo("MAT001");
        materia.setCreditos(4);

        requestDTO = new MateriaRequestDTO();
        requestDTO.setNombre("Matemáticas");
        requestDTO.setCodigo("MAT001");
        requestDTO.setCreditos(4);

        responseDTO = new MateriaResponseDTO();
        responseDTO.setId(1L);
        responseDTO.setNombre("Matemáticas");
        responseDTO.setCodigo("MAT001");
        responseDTO.setCreditos(4);
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Crear una materia")
    void crearMateriaTest() {

        when(dtoMapper.toMateriaEntity(any(MateriaRequestDTO.class))).thenReturn(materia);
        when(materiaRepository.save(any(Materia.class))).thenReturn(materia);
        when(dtoMapper.toMateriaResponseDTO(any(Materia.class))).thenReturn(responseDTO);

        MateriaResponseDTO resultado = materiaService.crearMateria(requestDTO);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        verify(materiaRepository).save(materia);
    }

    @Test
    @DisplayName("Requerimiento: Listar todas las materias")
    void obtenerTodosTest() {

        when(materiaRepository.findAll()).thenReturn(List.of(materia));
        when(dtoMapper.toMateriaResponseDTOList(anyList())).thenReturn(List.of(responseDTO));

        List<MateriaResponseDTO> resultados = materiaService.obtenerTodos();

        assertThat(resultados).hasSize(1);
        verify(materiaRepository).findAll();
    }

    @Test
    @DisplayName("Requerimiento: Listar todas las materias (Lista vacía)")
    void obtenerTodosListaVaciaTest() {

        when(materiaRepository.findAll()).thenReturn(List.of());
        when(dtoMapper.toMateriaResponseDTOList(anyList())).thenReturn(List.of());

        List<MateriaResponseDTO> resultados = materiaService.obtenerTodos();

        assertThat(resultados).isEmpty();
        verify(materiaRepository).findAll();
    }

    @Test
    @DisplayName("Requerimiento: Consultar una materia por id (Caso Éxito)")
    void obtenerMateriaTest() {

        when(materiaRepository.findById(1L)).thenReturn(Optional.of(materia));
        when(dtoMapper.toMateriaResponseDTO(materia)).thenReturn(responseDTO);

        MateriaResponseDTO resultado = materiaService.obtenerMateria(1L);

        assertThat(resultado).isNotNull();
        verify(materiaRepository).findById(1L);
    }

    @Test
    @DisplayName("Requerimiento: Consultar una materia por id (Caso Error)")
    void obtenerMateriaNotFoundTest() {

        when(materiaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> materiaService.obtenerMateria(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Materia con ID 1 no encontrada");
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Requerimiento: Actualizar una materia")
    void actualizarMateriaTest() {

        when(materiaRepository.findById(1L)).thenReturn(Optional.of(materia));
        when(materiaRepository.save(any(Materia.class))).thenReturn(materia);
        when(dtoMapper.toMateriaResponseDTO(any(Materia.class))).thenReturn(responseDTO);

        MateriaResponseDTO resultado = materiaService.actualizarMateria(1L, requestDTO);

        assertThat(resultado).isNotNull();
        
        ArgumentCaptor<Materia> captor = ArgumentCaptor.forClass(Materia.class);
        verify(materiaRepository).save(captor.capture());
        Materia materiaGuardada = captor.getValue();
        
        assertThat(materiaGuardada.getNombre()).isEqualTo("Matemáticas");
        assertThat(materiaGuardada.getCodigo()).isEqualTo("MAT001");
        assertThat(materiaGuardada.getCreditos()).isEqualTo(4);
    }

    @Test
    @SuppressWarnings("null")
    @DisplayName("Actualizar Materia: Debe lanzar excepción si el ID no existe")
    void actualizarMateriaNotFoundTest() {
        // Arrange
        when(materiaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> materiaService.actualizarMateria(99L, requestDTO))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Materia con ID 99 no encontrada");

        verify(materiaRepository, never()).save(any(Materia.class));
    }

    @Test
    @DisplayName("Requerimiento: Eliminar una materia")
    void eliminarMateriaTest() {
        when(materiaRepository.findById(1L)).thenReturn(Optional.of(materia));
        doNothing().when(materiaRepository).deleteById(1L);

        materiaService.eliminarMateria(1L);

        verify(materiaRepository).findById(1L);
        verify(materiaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Eliminar Materia: Debe lanzar excepción si el ID no existe")
    void eliminarMateriaNotFoundTest() {
        when(materiaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> materiaService.eliminarMateria(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Materia con ID 99 no encontrada");

        verify(materiaRepository, never()).deleteById(anyLong());
    }
}
