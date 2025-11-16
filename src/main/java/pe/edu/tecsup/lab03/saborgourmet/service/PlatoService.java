package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.Plato;
import pe.edu.tecsup.lab03.saborgourmet.repository.PlatoRepository;

import java.util.List;

@Service
public class PlatoService {

    private final PlatoRepository repo;

    public PlatoService(PlatoRepository repo) {
        this.repo = repo;
    }

    public List<Plato> listar() {
        return repo.findAll();
    }

    public Plato buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado: " + id));
    }

    public Plato guardar(Plato plato) {
        return repo.save(plato);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
