package com.prueba.backend.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.prueba.backend.model.Alumno;
import com.prueba.backend.model.Materia;
import com.prueba.backend.model.Nota;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class NotaRepositoryTest {

    @Autowired
    private  NotaRepository notaRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("Debe registrar una nota para un alumno en una materia")
    void testRegistrarNota() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Juan");
        alumno.setApellido("Perez");
        alumno.setEmail("juan.perez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(2000, 1, 1));
        Alumno alumnoGuardado = entityManager.persist(alumno);

        Materia materia = new Materia();
        materia.setNombre("Matemáticas");
        materia.setCodigo("MAT-101");
        materia.setCreditos(4);
        Materia materiaGuardada = entityManager.persist(materia);

        Nota nota = new Nota();
        nota.setValor(4.5);
        nota.setFecha_registro(LocalDateTime.of(2026, 4, 15, 10, 30, 0));
        nota.setAlumno(alumnoGuardado);
        nota.setMateria(materiaGuardada);

        Nota notaGuardada = notaRepository.save(nota);

        assertThat(notaGuardada.getId()).isNotNull();
        assertThat(notaGuardada.getValor()).isEqualTo(4.5);
        assertThat(notaGuardada.getFecha_registro()).isEqualTo(LocalDateTime.of(2026, 4, 15, 10, 30, 0));
        assertThat(notaGuardada.getAlumno().getEmail()).isEqualTo("juan.perez@email.com");
        assertThat(notaGuardada.getMateria().getCodigo()).isEqualTo("MAT-101");
    }

    @Test
    @DisplayName("Debe listar notas por alumno en cada materia")
    void testListarNotasPorAlumno() {
        Alumno alumno = new Alumno();
        alumno.setNombre("Maria");
        alumno.setApellido("Gomez");
        alumno.setEmail("maria.gomez@email.com");
        alumno.setFecha_nacimiento(LocalDate.of(1999, 5, 15));
        Alumno alumnoGuardado = entityManager.persist(alumno);

        Alumno alumno2 = new Alumno();
        alumno2.setNombre("Carlos");
        alumno2.setApellido("Lopez");
        alumno2.setEmail("carlos.lopez@email.com");
        alumno2.setFecha_nacimiento(LocalDate.of(1998, 3, 10));
        Alumno alumno2Guardado = entityManager.persist(alumno2);

        Materia materia1 = new Materia();
        materia1.setNombre("Física");
        materia1.setCodigo("FIS-102");
        materia1.setCreditos(3);
        Materia materia1Guardada = entityManager.persist(materia1);

        Materia materia2 = new Materia();
        materia2.setNombre("Química");
        materia2.setCodigo("QUI-103");
        materia2.setCreditos(3);
        Materia materia2Guardada = entityManager.persist(materia2);

        Nota nota1 = new Nota();
        nota1.setValor(3.8);
        nota1.setFecha_registro(LocalDateTime.of(2026, 4, 15, 9, 0, 0));
        nota1.setAlumno(alumnoGuardado);
        nota1.setMateria(materia1Guardada);
        entityManager.persist(nota1);

        Nota nota2 = new Nota();
        nota2.setValor(4.2);
        nota2.setFecha_registro(LocalDateTime.of(2026, 4, 15, 10, 0, 0));
        nota2.setAlumno(alumnoGuardado);
        nota2.setMateria(materia2Guardada);
        entityManager.persist(nota2);

        Nota nota3 = new Nota();
        nota3.setValor(3.5);
        nota3.setFecha_registro(LocalDateTime.of(2026, 4, 15, 11, 0, 0));
        nota3.setAlumno(alumno2Guardado);
        nota3.setMateria(materia1Guardada);
        entityManager.persist(nota3);

        entityManager.flush();
        entityManager.clear();

        List<Nota> notasMaria = notaRepository.findByAlumnoId(alumnoGuardado.getId());
        List<Nota> notasCarlos = notaRepository.findByAlumnoId(alumno2Guardado.getId());

        assertThat(notasMaria).hasSize(2);
        assertThat(notasMaria).extracting(Nota::getValor).containsExactlyInAnyOrder(3.8, 4.2);

        assertThat(notasCarlos).hasSize(1);
        assertThat(notasCarlos).extracting(Nota::getValor).containsExactlyInAnyOrder(3.5);
    }
}
