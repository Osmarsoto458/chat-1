package com.example.demo;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class ClveController {

    @GetMapping("/")
    public String mostrarFormulario() {
        return "formulario";
    }

    @PostMapping("/generar")
    public String generarClave(
            @RequestParam("nombre") String nombre,
            @RequestParam("apellido") String apellido,
            @RequestParam("anio") int anio,
            @RequestParam("mes") int mes,
            @RequestParam("dia") int dia,
            Model model) {

        // Normalizamos
        nombre = nombre.trim();
        apellido = apellido.trim();

        // Reglas: 2 letras del nombre, 1 del apellido, últimos 2 dígitos del año, mes, día
        String clave = nombre.substring(0, Math.min(2, nombre.length())).toUpperCase()
                + apellido.substring(0, 1).toUpperCase()
                + String.valueOf(anio).substring(2)
                + mes
                + dia;

        model.addAttribute("clave", clave);
        model.addAttribute("nombre", nombre);
        model.addAttribute("apellido", apellido);
        model.addAttribute("anio", anio);
        model.addAttribute("mes", mes);
        model.addAttribute("dia", dia);

        return "resultado";
    }
}

