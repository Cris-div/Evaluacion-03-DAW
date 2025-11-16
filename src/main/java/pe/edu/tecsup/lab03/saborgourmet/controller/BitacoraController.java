package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Bitacora;
import pe.edu.tecsup.lab03.saborgourmet.repository.BitacoraRepository;

import java.util.List;

@RestController
@RequestMapping("/api/bitacora")
public class BitacoraController {

    private final BitacoraRepository repo;

    public BitacoraController(BitacoraRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Bitacora> listar() {
        return repo.findAll();
    }
}
