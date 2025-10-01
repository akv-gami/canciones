package com.jesusvilla.servicios;

import java.util.List;
import org.springframework.stereotype.Service;
import com.jesusvilla.modelos.Cancion;
import com.jesusvilla.repositorios.RepositorioCanciones;

@Service
public class ServicioCanciones {
    
    // Inyección de dependencias del repositorio
    private final RepositorioCanciones repoCanciones;
    
    // Se usa inyección por constructor, es una mejor práctica que @Autowired en el atributo.
    public ServicioCanciones(RepositorioCanciones repoCanciones) {
        this.repoCanciones = repoCanciones;
    }

    /**
     * Devuelve una lista de todas las canciones.
     * @return Lista de objetos Cancion.
     */
    public List<Cancion> obtenerTodasLasCanciones() {
        return (List<Cancion>) repoCanciones.findAll();
    }
    
    /**
     * Devuelve un objeto Cancion por su ID.
     * @param id El ID de la canción a buscar.
     * @return El objeto Cancion si se encuentra, de lo contrario, null.
     */
    public Cancion obtenerCancionPorId(Long id) {
        // .findById() devuelve un Optional, usamos .orElse(null) para obtener el objeto o null.
        return repoCanciones.findById(id).orElse(null);
    }
}