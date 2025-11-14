package com.TCC.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.TCC.app.entity.Usuario;
import java.util.List;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    // Buscar por correo
    Usuario findByCorreo(String correo);

    // Login: correo + clave
    Usuario findByCorreoAndClave(String correo, String clave);

    // Obtener usuarios por rol (cliente, usuario, conductor, admin)
    List<Usuario> findByRol(String rol);

}
