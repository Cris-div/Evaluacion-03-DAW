package pe.edu.tecsup.lab03.saborgourmet.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.*;
import pe.edu.tecsup.lab03.saborgourmet.repository.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepo;
    private final DetallePedidoRepository detalleRepo;
    private final PlatoRepository platoRepo;
    private final PlatoInsumoRepository platoInsumoRepo;
    private final InsumoRepository insumoRepo;

    public PedidoController(PedidoRepository pedidoRepo,
                            DetallePedidoRepository detalleRepo,
                            PlatoRepository platoRepo,
                            PlatoInsumoRepository platoInsumoRepo,
                            InsumoRepository insumoRepo) {
        this.pedidoRepo = pedidoRepo;
        this.detalleRepo = detalleRepo;
        this.platoRepo = platoRepo;
        this.platoInsumoRepo = platoInsumoRepo;
        this.insumoRepo = insumoRepo;
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Long id) {
        return pedidoRepo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {

        pedido.setFechaHora(LocalDateTime.now());
        pedido.setEstado("pendiente");
        Pedido saved = pedidoRepo.save(pedido);

        // Calcular subtotales + reducir stock
        for (DetallePedido det : pedido.getDetalles()) {

            Plato plato = platoRepo.findById(det.getPlato().getIdPlato()).orElseThrow();
            BigDecimal subtotal = plato.getPrecio()
                    .multiply(BigDecimal.valueOf(det.getCantidad()));

            det.setPedido(saved);
            det.setSubtotal(subtotal);
            detalleRepo.save(det);

            // Reducir stock por cada insumo del plato
            List<PlatoInsumo> listaInsumos = platoInsumoRepo.findByPlato(plato);
            for (PlatoInsumo pi : listaInsumos) {
                Insumo insumo = pi.getInsumo();
                double totalReducir = pi.getCantidadUsada() * det.getCantidad();
                insumo.setStock(insumo.getStock() - totalReducir);
                insumoRepo.save(insumo);
            }
        }

        return saved;
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Pedido> cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        return pedidoRepo.findById(id).map(existing -> {
            existing.setEstado(estado);
            return ResponseEntity.ok(pedidoRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }
}
