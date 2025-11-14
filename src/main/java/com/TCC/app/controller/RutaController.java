package com.TCC.app.controller;

import com.TCC.app.entity.Ruta;
import com.TCC.app.repository.RutaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
public class RutaController {

    @Autowired
    private RutaRepository rutaRepository;

    // Mostrar página de rutas
    @GetMapping("/rutas")
    public String listarRutas(Model model) {

        List<Ruta> rutas = rutaRepository.findAll();
        model.addAttribute("rutas", rutas);

        return "rutas";   // tu rutas.html
    }

    // Crear ruta desde el formulario
    @PostMapping("/rutas/crear")
    public String crearRuta(@RequestParam("nombre") String nombre,
                            @RequestParam("paradasTexto") String paradasTexto) {

        // paradas separadas por salto de línea
        List<String> paradas = Arrays.stream(paradasTexto.split("\\r?\\n"))
                                     .filter(s -> !s.isBlank())
                                     .toList();

        Ruta ruta = new Ruta(nombre, paradas);
        rutaRepository.save(ruta);

        return "redirect:/rutas";
    }
}
