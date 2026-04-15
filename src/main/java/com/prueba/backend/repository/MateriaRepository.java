package com.prueba.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.backend.model.Materia;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
    
}
