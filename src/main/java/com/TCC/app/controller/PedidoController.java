package com.TCC.app.controller;

import com.TCC.app.entity.Pedido;
import com.TCC.app.repository.PedidoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    // Mostrar formulario
    @GetMapping("/cliente/agendar")
    public String mostrarFormulario() {
        return "cliente-agendar";
    }

    // Guardar pedido
    @PostMapping("/cliente/guardar")
    public String guardarPedido(Pedido pedido, Model model) {

        try {
            pedido.setEstado("nuevo"); // estado inicial
            pedidoRepository.save(pedido);
            model.addAttribute("mensaje", "Solicitud enviada correctamente.");
        } catch (Exception e) {
            model.addAttribute("error", "Ocurrió un error al guardar.");
        }

        return "cliente-agendar";
    }
}
