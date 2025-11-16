package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Mesa;
import pe.edu.tecsup.lab03.saborgourmet.repository.MesaRepository;

import java.util.List;

@RestController
@RequestMapping("/api/mesas")
public class MesaController {

    private final MesaRepository repo;

    public MesaController(MesaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Mesa> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mesa> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mesa crear(@RequestBody Mesa m) {
        return repo.save(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mesa> actualizar(@PathVariable Long id, @RequestBody Mesa m) {
        return repo.findById(id).map(existing -> {
            existing.setNumero(m.getNumero());
            existing.setCapacidad(m.getCapacidad());
            existing.setEstado(m.getEstado());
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
