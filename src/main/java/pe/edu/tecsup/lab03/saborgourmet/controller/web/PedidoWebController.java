package pe.edu.tecsup.lab03.saborgourmet.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Pedido;
import pe.edu.tecsup.lab03.saborgourmet.service.*;

@Controller
@RequestMapping("/pedidos")
public class PedidoWebController {

    private final PedidoService pedidoService;
    private final MesaService mesaService;
    private final PlatoService platoService;

    public PedidoWebController(PedidoService pedidoService,
                               MesaService mesaService,
                               PlatoService platoService) {
        this.pedidoService = pedidoService;
        this.mesaService = mesaService;
        this.platoService = platoService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("pedidos", pedidoService.listar());
        return "pedidos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Pedido p = new Pedido();
        model.addAttribute("pedido", p);
        model.addAttribute("mesas", mesaService.listar());
        model.addAttribute("platos", platoService.listar());
        return "pedidos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pedido pedido) {
        pedidoService.guardar(pedido);
        return "redirect:/pedidos";
    }
}
