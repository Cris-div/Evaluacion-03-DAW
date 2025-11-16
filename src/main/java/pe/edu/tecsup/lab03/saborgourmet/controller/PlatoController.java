package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Plato;
import pe.edu.tecsup.lab03.saborgourmet.repository.PlatoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/platos")
public class PlatoController {

    private final PlatoRepository repo;

    public PlatoController(PlatoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Plato> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plato> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Plato crear(@RequestBody Plato p) {
        return repo.save(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plato> actualizar(@PathVariable Long id, @RequestBody Plato p) {
        return repo.findById(id).map(existing -> {

            existing.setNombre(p.getNombre());
            existing.setTipo(p.getTipo());
            existing.setPrecio(p.getPrecio());
            existing.setDescripcion(p.getDescripcion());
            existing.setActivo(p.isActivo());

            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
