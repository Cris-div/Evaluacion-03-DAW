package pe.edu.tecsup.lab03.saborgourmet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.lab03.saborgourmet.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);
}
