package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.DetallePedido;
import pe.edu.tecsup.lab03.saborgourmet.repository.DetallePedidoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetallePedidoController {

    private final DetallePedidoRepository repo;

    public DetallePedidoController(DetallePedidoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DetallePedido> listar() {
        return repo.findAll();
    }
}
