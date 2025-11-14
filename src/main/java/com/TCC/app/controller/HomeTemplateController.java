package com.TCC.app.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.TCC.app.entity.Usuario;
import com.TCC.app.repository.UsuarioRepository;

@Controller
public class HomeTemplateController {

	@Autowired
	private UsuarioRepository usuarioRepository;

	// ========== LOGIN ==========
	@GetMapping("/")
	public String login(Model model) {
		return "login";
	}

	@PostMapping("/usuarios/ingresar")
	public String ingresar(@RequestParam String correo, @RequestParam String clave, Model model, HttpSession session) {

		Usuario usuario = usuarioRepository.findByCorreo(correo);

		if (usuario == null) {
			model.addAttribute("error", "Usuario no encontrado");
			return "login";
		}

		if (!usuario.getClave().equals(clave)) {
			model.addAttribute("error", "Credenciales inválidas");
			return "login";
		}

		// Guardar datos importantes en la sesión
		session.setAttribute("correoUsuario", usuario.getCorreo());
		session.setAttribute("rolUsuario", usuario.getRol());
		session.setAttribute("idUsuario", usuario.getId());

		return "redirect:/index";
	}

	// ========== REGISTRO ==========
	@GetMapping("/usuarios/registro")
	public String mostrarRegistro() {
		return "registro";
	}

	@PostMapping("/usuarios/registrar")
	public String registrarUsuario(@RequestParam String nombre, @RequestParam String correo, 
	                               @RequestParam String clave, @RequestParam String rol, 
	                               Model model) {

	    // Verifica si el correo ya está registrado
	    if (usuarioRepository.findByCorreo(correo) != null) {
	        model.addAttribute("error", "El correo ya está registrado");
	        return "registro"; // Regresa al formulario si el correo ya existe
	    }

	    // Crea un nuevo usuario con el nombre, correo, clave y rol
	    Usuario nuevo = new Usuario();
	    nuevo.setNombre(nombre); // Asignar el nombre
	    nuevo.setCorreo(correo);
	    nuevo.setClave(clave);
	    nuevo.setRol(rol);

	    // Guardar el nuevo usuario en la base de datos
	    usuarioRepository.save(nuevo);

	    return "redirect:/"; // Redirige al login después de registrar al usuario
	}


	// ========== INDEX ==========
	@GetMapping("/index")
	public String mostrarIndex(Model model, HttpSession session) {

		String rolUsuario = (String) session.getAttribute("rolUsuario");

		if (rolUsuario == null) {
			return "redirect:/";
		}

		model.addAttribute("rolUsuario", rolUsuario);

		return "index";
	}

	// ========== CAMBIAR CONTRASEÑA ==========
	@GetMapping("/usuarios/cambiar-contrasena")
	public String mostrarFormularioCambioContrasena() {
		return "cambiar-contrasena";
	}

	@PostMapping("/usuarios/cambiar-contrasena")
	public String cambiarContrasena(@RequestParam String correo, @RequestParam String nuevaClave, Model model) {

		Usuario usuario = usuarioRepository.findByCorreo(correo);

		if (usuario == null) {
			model.addAttribute("error", "Usuario no encontrado");
			return "cambiar-contrasena";
		}

		usuario.setClave(nuevaClave);
		usuarioRepository.save(usuario);

		model.addAttribute("mensaje", "Contraseña cambiada exitosamente");

		return "redirect:/";
	}
}
