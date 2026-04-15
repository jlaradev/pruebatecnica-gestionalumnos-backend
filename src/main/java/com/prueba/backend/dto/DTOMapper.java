package com.prueba.backend.dto;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.prueba.backend.dto.alumno.AlumnoRequestDTO;
import com.prueba.backend.dto.alumno.AlumnoResponseDTO;
import com.prueba.backend.dto.materia.MateriaRequestDTO;
import com.prueba.backend.dto.materia.MateriaResponseDTO;
import com.prueba.backend.dto.nota.NotaRequestDTO;
import com.prueba.backend.dto.nota.NotaResponseDTO;
import com.prueba.backend.model.Alumno;
import com.prueba.backend.model.Materia;
import com.prueba.backend.model.Nota;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DTOMapper {

    Alumno toAlumnoEntity(AlumnoRequestDTO dto);
    AlumnoResponseDTO toAlumnoResponseDTO(Alumno alumno);
    List<AlumnoResponseDTO> toAlumnoResponseDTOList(List<Alumno> alumnos);

    Materia toMateriaEntity(MateriaRequestDTO dto);
    MateriaResponseDTO toMateriaResponseDTO(Materia materia);
    List<MateriaResponseDTO> toMateriaResponseDTOList(List<Materia> materias);

    Nota toNotaEntity(NotaRequestDTO dto);
    NotaResponseDTO toNotaResponseDTO(Nota nota);
    List<NotaResponseDTO> toNotaResponseDTOList(List<Nota> notas);
}
