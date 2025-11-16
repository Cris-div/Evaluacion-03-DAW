package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.DetallePedido;
import pe.edu.tecsup.lab03.saborgourmet.repository.DetallePedidoRepository;

import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository repo;

    public DetallePedidoService(DetallePedidoRepository repo) {
        this.repo = repo;
    }

    public List<DetallePedido> listar() {
        return repo.findAll();
    }
}
