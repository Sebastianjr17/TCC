package com.TCC.app.controller;

import com.TCC.app.entity.Usuario;
import com.TCC.app.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class AdminUsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // LISTAR USUARIOS
    @GetMapping
    public String listarUsuarios(Model model) {

        model.addAttribute("listaUsuarios", usuarioRepository.findAll());
        model.addAttribute("usuarioNuevo", new Usuario());

        return "admin-usuarios";
    }

    // CREAR USUARIO
    @PostMapping("/crear")
    public String crearUsuario(Usuario usuario) {

        usuarioRepository.save(usuario);
        return "redirect:/usuarios";
    }

    // CARGAR USUARIO PARA EDITAR
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable String id, Model model) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        model.addAttribute("usuarioEditar", usuario);
        model.addAttribute("listaUsuarios", usuarioRepository.findAll());

        return "admin-usuarios";
    }

    // GUARDAR CAMBIOS DE EDICIÓN
    @PostMapping("/actualizar")
    public String actualizarUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
        return "redirect:/usuarios";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable String id) {

        usuarioRepository.deleteById(id);
        return "redirect:/usuarios";
    }
}
