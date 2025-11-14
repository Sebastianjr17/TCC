package com.TCC.app.controller;

import com.TCC.app.entity.Pedido;
import com.TCC.app.entity.Usuario;
import com.TCC.app.repository.PedidoRepository;
import com.TCC.app.repository.UsuarioRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/operador")
public class OperadorController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // PANEL DEL OPERADOR
    @GetMapping("/panel")
    public String panelOperador(Model model, HttpSession session) {

        String rol = (String) session.getAttribute("rolUsuario");
        // Solo pueden entrar operador y admin
        if (rol == null || (!rol.equals("operador") && !rol.equals("admin"))) {
            return "redirect:/index";
        }

        boolean esAdmin = "admin".equals(rol);

        // Pedidos nuevos
        List<Pedido> pedidosNuevos = pedidoRepository.findByEstado("nuevo");

        // Pedidos ya asignados
        List<Pedido> pedidosAsignados = pedidoRepository.findByEstado("asignado");

        // Lista de conductores
        List<Usuario> conductores = usuarioRepository.findByRol("conductor");

        model.addAttribute("pedidosNuevos", pedidosNuevos);
        model.addAttribute("pedidosAsignados", pedidosAsignados);
        model.addAttribute("conductores", conductores);
        model.addAttribute("esAdmin", esAdmin);

        return "operador-panel";  // nombre de la vista
    }

    // ASIGNAR PEDIDO
    @PostMapping("/asignar")
    public String asignarPedido(@RequestParam String pedidoId,
                                @RequestParam String conductorCorreo,
                                HttpSession session) {

        // Solo el OPERADOR puede asignar; el admin no
        String rol = (String) session.getAttribute("rolUsuario");
        if (!"operador".equals(rol)) {
            return "redirect:/operador/panel";
        }

        Pedido p = pedidoRepository.findById(pedidoId).orElse(null);

        if (p != null) {

            // 👇 BUSCAMOS AL CONDUCTOR POR CORREO
            Usuario conductor = usuarioRepository.findByCorreo(conductorCorreo);

            if (conductor != null) {
                // 👇 AQUÍ GUARDAMOS EL NOMBRE, NO EL CORREO
                p.setConductorAsignado(conductor.getNombre());
            }

            p.setEstado("asignado");
            pedidoRepository.save(p);
        }

        return "redirect:/operador/panel";
    }


}

