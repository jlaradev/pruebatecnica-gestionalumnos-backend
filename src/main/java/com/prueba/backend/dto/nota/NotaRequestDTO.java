package com.prueba.backend.dto.nota;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotaRequestDTO {

    @NotNull
    @Min(0)
    @Max(5)
    private double valor;

    @NotNull
    private LocalDateTime fecha_registro;

    @NotNull
    private Long alumno_id;

    @NotNull
    private Long materia_id;
}
