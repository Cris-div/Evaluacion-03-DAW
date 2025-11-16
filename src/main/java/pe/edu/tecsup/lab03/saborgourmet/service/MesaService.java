package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.Mesa;
import pe.edu.tecsup.lab03.saborgourmet.repository.MesaRepository;

import java.util.List;

@Service
public class MesaService {

    private final MesaRepository repo;

    public MesaService(MesaRepository repo) {
        this.repo = repo;
    }

    public List<Mesa> listar() {
        return repo.findAll();
    }

    public Mesa buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada: " + id));
    }

    public Mesa guardar(Mesa mesa) {
        return repo.save(mesa);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}

