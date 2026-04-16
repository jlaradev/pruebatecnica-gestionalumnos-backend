package com.prueba.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.prueba.backend.dto.materia.MateriaRequestDTO;
import com.prueba.backend.dto.materia.MateriaResponseDTO;
import com.prueba.backend.service.MateriaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/materias")
@RequiredArgsConstructor
public class MateriaController {

    private final MateriaService materiaService;

    @PostMapping
    public ResponseEntity<MateriaResponseDTO> crearMateria(@Valid @RequestBody MateriaRequestDTO materiaRequestDTO) {
        MateriaResponseDTO materiaCreada = materiaService.crearMateria(materiaRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(materiaCreada);
    }

    @GetMapping
    public ResponseEntity<List<MateriaResponseDTO>> obtenerTodos() {
        List<MateriaResponseDTO> materias = materiaService.obtenerTodos();
        return ResponseEntity.ok(materias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MateriaResponseDTO> obtenerMateriaPorId(@PathVariable Long id) {
        MateriaResponseDTO materia = materiaService.obtenerMateria(id);
        return ResponseEntity.ok(materia);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MateriaResponseDTO> actualizarMateria(
            @PathVariable Long id,
            @Valid @RequestBody MateriaRequestDTO materiaRequestDTO) {
        MateriaResponseDTO materiaActualizada = materiaService.actualizarMateria(id, materiaRequestDTO);
        return ResponseEntity.ok(materiaActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMateria(@PathVariable Long id) {
        materiaService.eliminarMateria(id);
        return ResponseEntity.noContent().build();
    }
}
