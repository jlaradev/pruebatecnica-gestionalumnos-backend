package com.prueba.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.prueba.backend.dto.nota.NotaRequestDTO;
import com.prueba.backend.dto.nota.NotaResponseDTO;
import com.prueba.backend.service.NotaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
public class NotaController {

    private final NotaService notaService;

    @PostMapping
    public ResponseEntity<NotaResponseDTO> crearNota(@Valid @RequestBody NotaRequestDTO notaRequestDTO) {
        NotaResponseDTO notaCreada = notaService.crearNota(notaRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(notaCreada);
    }

    @GetMapping("/alumno/{alumnoId}")
    public ResponseEntity<List<NotaResponseDTO>> obtenerNotasPorAlumno(@PathVariable Long alumnoId) {
        List<NotaResponseDTO> notas = notaService.obtenerNotasPorAlumno(alumnoId);
        return ResponseEntity.ok(notas);
    }
}
