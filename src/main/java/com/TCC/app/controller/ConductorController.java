package com.TCC.app.controller;

import com.TCC.app.entity.Pedido;
import com.TCC.app.repository.PedidoRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/conductor")
public class ConductorController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping("/app")
    public String appConductor(Model model, HttpSession session) {

        // correo del conductor logueado
        String correoConductor = (String) session.getAttribute("correoUsuario");

        if (correoConductor == null) 
            return "redirect:/";

        // Trae pedidos asignados a ese conductor
        List<Pedido> pedidos = pedidoRepository.findByConductorAsignado(correoConductor);

        model.addAttribute("pedidos", pedidos);
        model.addAttribute("conductor", correoConductor);

        return "conductor-app";
    }

    @GetMapping("/entregar/{id}")
    public String entregar(@PathVariable String id) {

        Pedido pedido = pedidoRepository.findById(id).orElse(null);

        if (pedido != null) {
            pedido.setEstado("completado");
            pedidoRepository.save(pedido);
        }

        return "redirect:/conductor/app";
    }
}
