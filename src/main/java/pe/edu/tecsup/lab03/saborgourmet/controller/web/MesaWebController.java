package pe.edu.tecsup.lab03.saborgourmet.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Mesa;
import pe.edu.tecsup.lab03.saborgourmet.service.MesaService;

@Controller
@RequestMapping("/mesas")
public class MesaWebController {

    private final MesaService mesaService;

    public MesaWebController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("mesas", mesaService.listar());
        return "mesas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("mesa", new Mesa());
        return "mesas/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("mesa", mesaService.buscarPorId(id));
        return "mesas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Mesa mesa) {
        mesaService.guardar(mesa);
        return "redirect:/mesas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        mesaService.eliminar(id);
        return "redirect:/mesas";
    }
}
