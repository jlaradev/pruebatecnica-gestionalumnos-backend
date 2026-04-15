package com.prueba.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.backend.model.Nota;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {
    
}
