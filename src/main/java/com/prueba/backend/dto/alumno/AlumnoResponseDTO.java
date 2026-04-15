package com.prueba.backend.dto.alumno;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoResponseDTO {

    private Long id;

    private String nombre;

    private String apellido;

    private String email;

    private LocalDate fecha_nacimiento;
}
