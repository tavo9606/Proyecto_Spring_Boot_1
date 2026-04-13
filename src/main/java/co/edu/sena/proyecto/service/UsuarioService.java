package co.edu.sena.proyecto.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import co.edu.sena.proyecto.model.Usuario;
import co.edu.sena.proyecto.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public Usuario login(String usuario, String password, String rol) {

        Usuario user = repo.findByUsuarioAndRol(usuario, rol);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}