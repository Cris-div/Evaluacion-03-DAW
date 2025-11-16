package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.Usuario;
import pe.edu.tecsup.lab03.saborgourmet.repository.UsuarioRepository;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Usuario buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
    }

    public Usuario guardar(Usuario u) {
        // Si es edición y la contraseña viene vacía, no la cambiamos
        if (u.getIdUsuario() != null) {
            Usuario original = repo.findById(u.getIdUsuario()).orElseThrow();
            if (u.getPassword() == null || u.getPassword().isBlank()) {
                u.setPassword(original.getPassword());
            } else {
                u.setPassword(encoder.encode(u.getPassword()));
            }
        } else {
            u.setPassword(encoder.encode(u.getPassword()));
        }

        return repo.save(u);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
