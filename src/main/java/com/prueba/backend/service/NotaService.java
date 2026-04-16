package com.prueba.backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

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

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotaService {

    private final NotaRepository notaRepository;
    private final AlumnoRepository alumnoRepository;
    private final MateriaRepository materiaRepository;
    private final DTOMapper dtoMapper;

    @SuppressWarnings("null")
    public NotaResponseDTO crearNota(NotaRequestDTO notaRequestDTO) {
        Alumno alumno = alumnoRepository.findById(notaRequestDTO.getAlumno_id())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Alumno con ID %d no encontrado", notaRequestDTO.getAlumno_id())));
        
        Materia materia = materiaRepository.findById(notaRequestDTO.getMateria_id())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Materia con ID %d no encontrada", notaRequestDTO.getMateria_id())));
        
        Nota nota = dtoMapper.toNotaEntity(notaRequestDTO);
        nota.setAlumno(alumno);
        nota.setMateria(materia);
        
        Nota notaGuardada = notaRepository.save(nota);
        
        NotaResponseDTO response = dtoMapper.toNotaResponseDTO(notaGuardada);
        response.setAlumno_id(alumno.getId());
        response.setMateria_id(materia.getId());
        
        return response;
    }

    public List<NotaResponseDTO> obtenerNotasPorAlumno(Long alumnoId) {
        List<Nota> notas = notaRepository.findByAlumnoId(alumnoId);
        
        return notas.stream().map(nota -> {
            NotaResponseDTO response = dtoMapper.toNotaResponseDTO(nota);
            response.setAlumno_id(nota.getAlumno().getId());
            response.setMateria_id(nota.getMateria().getId());
            return response;
        }).collect(Collectors.toList());
    }
}