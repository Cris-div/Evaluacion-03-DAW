package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.Insumo;
import pe.edu.tecsup.lab03.saborgourmet.repository.InsumoRepository;

import java.util.List;

@Service
public class InsumoService {

    private final InsumoRepository repo;

    public InsumoService(InsumoRepository repo) {
        this.repo = repo;
    }

    public List<Insumo> listar() {
        return repo.findAll();
    }

    public Insumo buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado: " + id));
    }

    public Insumo guardar(Insumo insumo) {
        return repo.save(insumo);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Insumo no existe: " + id);
        }
        repo.deleteById(id);
    }
}
