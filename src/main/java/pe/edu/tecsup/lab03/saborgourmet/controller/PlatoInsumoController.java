package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.PlatoInsumo;
import pe.edu.tecsup.lab03.saborgourmet.repository.PlatoInsumoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/plato-insumo")
public class PlatoInsumoController {

    private final PlatoInsumoRepository repo;

    public PlatoInsumoController(PlatoInsumoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<PlatoInsumo> listar() {
        return repo.findAll();
    }

    @PostMapping
    public PlatoInsumo crear(@RequestBody PlatoInsumo pi) {
        return repo.save(pi);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
