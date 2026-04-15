package com.prueba.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prueba.backend.dto.DTOMapper;
import com.prueba.backend.dto.materia.MateriaRequestDTO;
import com.prueba.backend.dto.materia.MateriaResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.model.Materia;
import com.prueba.backend.repository.MateriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MateriaService {

    private final MateriaRepository materiaRepository;
    private final DTOMapper dtoMapper;
    
    @SuppressWarnings("null")
    private Materia obtenerMateriaPorId(Long id) {
        return materiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Materia con ID %d no encontrada", id)));
    }

    @SuppressWarnings("null")
    public MateriaResponseDTO crearMateria(MateriaRequestDTO materiaRequestDTO) {
        Materia materia = dtoMapper.toMateriaEntity(materiaRequestDTO);
        Materia materiaGuardada = materiaRepository.save(materia);
        return dtoMapper.toMateriaResponseDTO(materiaGuardada);
    }

    public MateriaResponseDTO obtenerMateria(Long id) {
        Materia materia = obtenerMateriaPorId(id);
        return dtoMapper.toMateriaResponseDTO(materia);
    }

    public List<MateriaResponseDTO> obtenerTodos() {
        List<Materia> materias = materiaRepository.findAll();
        return dtoMapper.toMateriaResponseDTOList(materias);
    }

    public MateriaResponseDTO actualizarMateria(Long id, MateriaRequestDTO materiaRequestDTO) {
        Materia materia = obtenerMateriaPorId(id);

        materia.setNombre(materiaRequestDTO.getNombre());
        materia.setCodigo(materiaRequestDTO.getCodigo());
        materia.setCreditos(materiaRequestDTO.getCreditos());

        Materia materiaActualizada = materiaRepository.save(materia);
        return dtoMapper.toMateriaResponseDTO(materiaActualizada);
    }

    @SuppressWarnings("null")
    public void eliminarMateria(Long id) {
        obtenerMateriaPorId(id);
        materiaRepository.deleteById(id);
    }
}
