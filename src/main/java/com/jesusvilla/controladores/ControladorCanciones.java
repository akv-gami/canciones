package com.jesusvilla.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.jesusvilla.servicios.ServicioCanciones;

@Controller
public class ControladorCanciones {
    
    private final ServicioCanciones servicioCanciones;

    public ControladorCanciones(ServicioCanciones servicioCanciones) {
        this.servicioCanciones = servicioCanciones;
    }
    
    /**
     * Ruta para mostrar la lista de todas las canciones.
     */
    @GetMapping("/canciones")
    public String desplegarCanciones(Model model) {
        model.addAttribute("listaCanciones", servicioCanciones.obtenerTodasLasCanciones());
        return "canciones";
    }
    
    /**
     * Ruta para mostrar el detalle de una canción específica por su ID.
     */
    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable("idCancion") Long id, Model model) {
        model.addAttribute("cancion", servicioCanciones.obtenerCancionPorId(id));
        return "detalleCancion";
    }
}