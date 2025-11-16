package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Insumo;
import pe.edu.tecsup.lab03.saborgourmet.repository.InsumoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
public class InsumoController {

    private final InsumoRepository repo;

    public InsumoController(InsumoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Insumo> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Insumo> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Insumo crear(@RequestBody Insumo i) {
        return repo.save(i);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Insumo> actualizar(@PathVariable Long id, @RequestBody Insumo i) {
        return repo.findById(id).map(existing -> {

            existing.setNombre(i.getNombre());
            existing.setUnidadMedida(i.getUnidadMedida());
            existing.setStock(i.getStock());
            existing.setStockMinimo(i.getStockMinimo());
            existing.setPrecioCompra(i.getPrecioCompra());
            existing.setActivo(i.isActivo());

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
