package com.prueba.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prueba.backend.dto.DTOMapper;
import com.prueba.backend.dto.alumno.AlumnoRequestDTO;
import com.prueba.backend.dto.alumno.AlumnoResponseDTO;
import com.prueba.backend.exception.ResourceNotFoundException;
import com.prueba.backend.model.Alumno;
import com.prueba.backend.repository.AlumnoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final DTOMapper dtoMapper;
    
    @SuppressWarnings("null")
    private Alumno obtenerAlumnoPorId(Long id) {
        return alumnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Alumno con ID %d no encontrado", id)));
    }

    @SuppressWarnings("null")
    public AlumnoResponseDTO crearAlumno(AlumnoRequestDTO alumnoRequestDTO) {
        Alumno alumno = dtoMapper.toAlumnoEntity(alumnoRequestDTO);
        Alumno alumnoGuardado = alumnoRepository.save(alumno);
        return dtoMapper.toAlumnoResponseDTO(alumnoGuardado);
    }

    public AlumnoResponseDTO obtenerAlumno(Long id) {
        Alumno alumno = obtenerAlumnoPorId(id);
        return dtoMapper.toAlumnoResponseDTO(alumno);
    }

    public List<AlumnoResponseDTO> obtenerTodos() {
        List<Alumno> alumnos = alumnoRepository.findAll();
        return dtoMapper.toAlumnoResponseDTOList(alumnos);
    }

    public AlumnoResponseDTO actualizarAlumno(Long id, AlumnoRequestDTO alumnoRequestDTO) {
        Alumno alumno = obtenerAlumnoPorId(id);

        alumno.setNombre(alumnoRequestDTO.getNombre());
        alumno.setApellido(alumnoRequestDTO.getApellido());
        alumno.setEmail(alumnoRequestDTO.getEmail());
        alumno.setFecha_nacimiento(alumnoRequestDTO.getFecha_nacimiento());

        Alumno alumnoActualizado = alumnoRepository.save(alumno);
        return dtoMapper.toAlumnoResponseDTO(alumnoActualizado);
    }

    @SuppressWarnings("null")
    public void eliminarAlumno(Long id) {
        obtenerAlumnoPorId(id);
        alumnoRepository.deleteById(id);
    }
}
