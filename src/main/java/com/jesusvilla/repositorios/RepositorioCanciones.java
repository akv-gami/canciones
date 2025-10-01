package com.jesusvilla.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.jesusvilla.modelos.Cancion;

@Repository
public interface RepositorioCanciones extends CrudRepository<Cancion, Long> {
    
    // No need to redeclare findAll(): CrudRepository already provides a non-null Iterable<Cancion> findAll()
    
}