package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.PlatoInsumo;
import pe.edu.tecsup.lab03.saborgourmet.repository.PlatoInsumoRepository;

import java.util.List;

@Service
public class PlatoInsumoService {

    private final PlatoInsumoRepository repo;

    public PlatoInsumoService(PlatoInsumoRepository repo) {
        this.repo = repo;
    }

    public List<PlatoInsumo> listar() {
        return repo.findAll();
    }

    public PlatoInsumo guardar(PlatoInsumo pi) {
        return repo.save(pi);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
