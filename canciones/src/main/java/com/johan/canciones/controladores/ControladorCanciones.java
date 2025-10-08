package com.johan.canciones.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.johan.canciones.modelos.Cancion;
import com.johan.canciones.servicios.ServicioCanciones;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;






@Controller
public class ControladorCanciones {
    @Autowired
    private final ServicioCanciones servicioCanciones;

    public ControladorCanciones(ServicioCanciones servicioCanciones){
        this.servicioCanciones = servicioCanciones;
    }

    @GetMapping("/canciones")
    public String desplegarCanciones(Model modelo) {
        List<Cancion> listaCanciones = this.servicioCanciones.obtenerTodasLasCanciones();
        modelo.addAttribute("listaCancions", listaCanciones);
        return "canciones";
    }


    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable Long idCancion, 
                                            Model model) {
        Cancion cancion =servicioCanciones.obtenerCancionPorId(idCancion);
        if (cancion != null) {
            model.addAttribute("cancion", cancion);
            return "detalleCancion";
        }
        return "redirect:/canciones";
    }
    
    

    @GetMapping("/canciones/formulario/agregar")
    public String formularioAgregarCancion(@ModelAttribute("nuevaCancion") Cancion nuevaCancion) {
        return "agregarCancion";
    }
    
    @PostMapping("/canciones/procesa/agregar") /* tiene que ser la misma que el formulario : action="/canciones/procesa/agregar" */
    public String postMethodName(@Valid @ModelAttribute("nuevaCancion") Cancion nuevaCancion,
                                BindingResult validaciones) {

        if (validaciones.hasErrors()) {
            return "agregarCancion";
        }
        this.servicioCanciones.agregarCancion(nuevaCancion);
        return "redirect:/canciones";
    }
    
}
