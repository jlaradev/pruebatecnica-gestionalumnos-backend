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

import com.prueba.backend.dto.alumno.AlumnoRequestDTO;
import com.prueba.backend.dto.alumno.AlumnoResponseDTO;
import com.prueba.backend.service.AlumnoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoService alumnoService;

    @PostMapping
    public ResponseEntity<AlumnoResponseDTO> crearAlumno(@Valid @RequestBody AlumnoRequestDTO alumnoRequestDTO) {
        AlumnoResponseDTO alumnoCreado = alumnoService.crearAlumno(alumnoRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(alumnoCreado);
    }

    @GetMapping
    public ResponseEntity<List<AlumnoResponseDTO>> obtenerTodos() {
        List<AlumnoResponseDTO> alumnos = alumnoService.obtenerTodos();
        return ResponseEntity.ok(alumnos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlumnoResponseDTO> obtenerAlumnoPorId(@PathVariable Long id) {
        AlumnoResponseDTO alumno = alumnoService.obtenerAlumno(id);
        return ResponseEntity.ok(alumno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlumnoResponseDTO> actualizarAlumno(
            @PathVariable Long id,
            @Valid @RequestBody AlumnoRequestDTO alumnoRequestDTO) {
        AlumnoResponseDTO alumnoActualizado = alumnoService.actualizarAlumno(id, alumnoRequestDTO);
        return ResponseEntity.ok(alumnoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlumno(@PathVariable Long id) {
        alumnoService.eliminarAlumno(id);
        return ResponseEntity.noContent().build();
    }
}
