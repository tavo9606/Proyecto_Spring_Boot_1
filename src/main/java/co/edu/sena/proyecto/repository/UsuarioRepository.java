package co.edu.sena.proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.edu.sena.proyecto.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u WHERE u.usuario = :usuario")
    Usuario buscarPorUsuario(@Param("usuario") String usuario);

    Usuario findByUsuarioAndRol(String usuario, String rol);
}