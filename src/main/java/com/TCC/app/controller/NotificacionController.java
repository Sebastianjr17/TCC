package com.TCC.app.controller;

import com.TCC.app.entity.Notificacion;
import com.TCC.app.repository.NotificacionRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionRepository notificacionRepository;

    // Panel principal
    @GetMapping
    public String panelNotificaciones(Model model, HttpSession session) {

        String rol = (String) session.getAttribute("rolUsuario");
        if (rol == null || !rol.equals("admin")) {
            return "redirect:/index";
        }

        List<Notificacion> notificaciones = notificacionRepository.findAll();
        model.addAttribute("notificaciones", notificaciones);
        model.addAttribute("nuevaNotificacion", new Notificacion());

        return "notificaciones";
    }

    // Crear / enviar nueva notificación
    @PostMapping("/crear")
    public String crearNotificacion(@ModelAttribute Notificacion nueva, Model model) {

        nueva.setEstado("Pendiente");
        nueva.setFecha(LocalDate.now().toString());

        notificacionRepository.save(nueva);

        return "redirect:/notificaciones";
    }

    // Marcar como enviada
    @GetMapping("/enviar/{id}")
    public String marcarEnviada(@PathVariable String id) {

        Notificacion n = notificacionRepository.findById(id).orElse(null);

        if (n != null) {
            n.setEstado("Enviado");
            notificacionRepository.save(n);
        }

        return "redirect:/notificaciones";
    }

    // Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        notificacionRepository.deleteById(id);
        return "redirect:/notificaciones";
    }
}
