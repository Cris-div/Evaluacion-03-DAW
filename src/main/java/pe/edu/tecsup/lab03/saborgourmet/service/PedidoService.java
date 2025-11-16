package pe.edu.tecsup.lab03.saborgourmet.service;

import org.springframework.stereotype.Service;
import pe.edu.tecsup.lab03.saborgourmet.entity.*;
import pe.edu.tecsup.lab03.saborgourmet.repository.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepo;
    private final DetallePedidoRepository detalleRepo;
    private final PlatoRepository platoRepo;
    private final PlatoInsumoRepository platoInsumoRepo;
    private final InsumoRepository insumoRepo;

    public PedidoService(PedidoRepository pedidoRepo,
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

    // LISTAR
    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }

    // BUSCAR
    public Pedido buscarPorId(Long id) {
        return pedidoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
    }

    // GUARDAR
    public Pedido guardar(Pedido pedido) {

        pedido.setFechaHora(LocalDateTime.now());
        pedido.setEstado("pendiente");

        Pedido saved = pedidoRepo.save(pedido);

        // Si no hay detalles, no hacer nada más
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            return saved;
        }

        for (DetallePedido det : pedido.getDetalles()) {

            Plato plato = platoRepo.findById(det.getPlato().getIdPlato())
                    .orElseThrow();

            // Subtotal
            BigDecimal subtotal = plato.getPrecio()
                    .multiply(BigDecimal.valueOf(det.getCantidad()));
            det.setSubtotal(subtotal);

            det.setPedido(saved);
            detalleRepo.save(det);

            // Disminuir stock de insumos
            List<PlatoInsumo> insumos = platoInsumoRepo.findByPlato(plato);

            for (PlatoInsumo pi : insumos) {
                Insumo insumo = pi.getInsumo();
                double cantidadReducir = pi.getCantidadUsada() * det.getCantidad();
                insumo.setStock(insumo.getStock() - cantidadReducir);
                insumoRepo.save(insumo);
            }
        }

        return saved;
    }

    // CAMBIAR ESTADO
    public Pedido cambiarEstado(Long id, String estado) {
        Pedido pedido = pedidoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));

        pedido.setEstado(estado);
        return pedidoRepo.save(pedido);
    }
}
