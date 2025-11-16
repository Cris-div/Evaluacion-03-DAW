package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.Bitacora;
import pe.edu.tecsup.lab03.saborgourmet.repository.BitacoraRepository;

import java.util.List;

@Service
public class BitacoraService {

    private final BitacoraRepository repo;

    public BitacoraService(BitacoraRepository repo) {
        this.repo = repo;
    }

    public List<Bitacora> listar() {
        return repo.findAll();
    }

    public Bitacora guardar(Bitacora b) {
        return repo.save(b);
    }
}
