package com.prueba.backend.dto.materia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MateriaResponseDTO {

    private Long id;

    private String nombre;

    private String codigo;

    private Integer creditos;
}
