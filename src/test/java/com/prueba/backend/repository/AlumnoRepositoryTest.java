package com.prueba.backend.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.prueba.backend.model.Alumno;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class AlumnoRepositoryTest {

    @Autowired
    private  AlumnoRepository alumnoRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("Debe persistir un alumno con todos sus campos")
    void testCrearAlumno() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Juan");
        alumno.setApellido("Perez");
        alumno.setEmail("juan.perez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(2000, 1, 1));

        Alumno guardado = alumnoRepository.save(alumno);

        assertThat(guardado.getId()).isNotNull();
        assertThat(guardado.getEmail()).isEqualTo("juan.perez@email.com");
        assertThat(guardado.getFecha_nacimiento()).isEqualTo(LocalDate.of(2000, 1, 1));
    }

    @Test
    @DisplayName("Debe retornar la lista completa de estudiantes")
    void testListarAlumnos() {
        Alumno alumno1 = new Alumno();
        alumno1.setNombre("Nombre1");
        alumno1.setApellido("Apellido1");
        alumno1.setEmail("alumno1@email.com");
        alumno1.setFecha_nacimiento(LocalDate.of(2001, 1, 1));
        entityManager.persist(alumno1);

        Alumno alumno2 = new Alumno();
        alumno2.setNombre("Nombre2");
        alumno2.setApellido("Apellido2");
        alumno2.setEmail("alumno2@email.com");
        alumno2.setFecha_nacimiento(LocalDate.of(2002, 2, 2));
        entityManager.persist(alumno2);
        
        entityManager.flush();
        entityManager.clear();

        List<Alumno> alumnos = alumnoRepository.findAll();

        assertThat(alumnos).hasSize(2);
        assertThat(alumnos).extracting(Alumno::getEmail).containsExactlyInAnyOrder("alumno1@email.com", "alumno2@email.com");
    }

    @Test
    @DisplayName("Debe encontrar al estudiante por su id")
    @SuppressWarnings("null")
    void testConsultarAlumnoPorId() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Maria");
        alumno.setApellido("Gomez");
        alumno.setEmail("maria.gomez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(1999, 5, 15));
        Alumno guardado = entityManager.persist(alumno);
        entityManager.flush();

        Optional<Alumno> encontrado = alumnoRepository.findById(guardado.getId());

        assertThat(encontrado).isPresent();
        assertThat(encontrado.get().getEmail()).isEqualTo("maria.gomez@email.com");
    }

    @Test
    @DisplayName("Debe modificar email del alumno")
    void testActualizarAlumno() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Carlos");
        alumno.setApellido("Lopez");
        alumno.setEmail("carlos.lopez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(1998, 3, 10));
        Alumno guardado = entityManager.persist(alumno);
        entityManager.flush();

        guardado.setEmail("lopez.carlos@email.com");
        Alumno actualizado = alumnoRepository.save(guardado);

        assertThat(actualizado.getEmail()).isEqualTo("lopez.carlos@email.com");
    }

    @Test
    @DisplayName("Debe eliminar un alumno")
    @SuppressWarnings("null")
    void testEliminarAlumno() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Ana");
        alumno.setApellido("Martinez");
        alumno.setEmail("ana.martinez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(2000, 7, 25));
        Alumno guardado = entityManager.persist(alumno);
        entityManager.flush();

        alumnoRepository.deleteById(guardado.getId());

        Optional<Alumno> eliminado = alumnoRepository.findById(guardado.getId());
        assertThat(eliminado).isNotPresent();
    }
}
