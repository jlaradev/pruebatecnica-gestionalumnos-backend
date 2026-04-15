package com.prueba.backend.dto.nota;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotaResponseDTO {

    private Long id;

    private double valor;

    private LocalDateTime fecha_registro;

    private Long alumno_id;

    private Long materia_id;
}
