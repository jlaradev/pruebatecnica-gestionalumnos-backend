package com.prueba.backend.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.prueba.backend.model.Materia;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class MateriaRepositoryTest {

    @Autowired
    private  MateriaRepository materiaRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("Debe persistir una materia con todos sus campos")
    void testCrearMateria() {
        Materia materia = new Materia();
        materia.setNombre("Matemáticas");
        materia.setCodigo("MAT-101");
        materia.setCreditos(4);

        Materia guardada = materiaRepository.save(materia);

        assertThat(guardada.getId()).isNotNull();
        assertThat(guardada.getCodigo()).isEqualTo("MAT-101");
        assertThat(guardada.getCreditos()).isEqualTo(4);
    }

    @Test
    @DisplayName("Debe retornar la lista completa de materias")
    void testListarMaterias() {
        Materia materia1 = new Materia();
        materia1.setNombre("Física");
        materia1.setCodigo("FIS-102");
        materia1.setCreditos(3);
        entityManager.persist(materia1);

        Materia materia2 = new Materia();
        materia2.setNombre("Química");
        materia2.setCodigo("QUI-103");
        materia2.setCreditos(3);
        entityManager.persist(materia2);
        
        entityManager.flush();
        entityManager.clear();

        List<Materia> materias = materiaRepository.findAll();

        assertThat(materias).hasSize(2);
        assertThat(materias).extracting(Materia::getCodigo).containsExactlyInAnyOrder("FIS-102", "QUI-103");
    }

    @Test
    @DisplayName("Debe encontrar la materia por su id")
    @SuppressWarnings("null")
    void testConsultarMateriaPorId() {
        Materia materia = new Materia();
        materia.setNombre("Historia");
        materia.setCodigo("HIS-104");
        materia.setCreditos(2);
        Materia guardada = entityManager.persist(materia);
        entityManager.flush();

        Optional<Materia> encontrada = materiaRepository.findById(guardada.getId());

        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getCodigo()).isEqualTo("HIS-104");
    }

    @Test
    @DisplayName("Debe modificar créditos de la materia")
    void testActualizarMateria() {
        Materia materia = new Materia();
        materia.setNombre("Literatura");
        materia.setCodigo("LIT-105");
        materia.setCreditos(2);
        Materia guardada = entityManager.persist(materia);
        entityManager.flush();

        guardada.setCreditos(3);
        Materia actualizada = materiaRepository.save(guardada);

        assertThat(actualizada.getCreditos()).isEqualTo(3);
    }

    @Test
    @DisplayName("Debe eliminar una materia")
    @SuppressWarnings("null")
    void testEliminarMateria() {
        Materia materia = new Materia();
        materia.setNombre("Inglés");
        materia.setCodigo("ING-106");
        materia.setCreditos(2);
        Materia guardada = entityManager.persist(materia);
        entityManager.flush();

        materiaRepository.deleteById(guardada.getId());

        Optional<Materia> eliminada = materiaRepository.findById(guardada.getId());
        assertThat(eliminada).isNotPresent();
    }
}
