package pe.edu.tecsup.lab03.saborgourmet.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Insumo;
import pe.edu.tecsup.lab03.saborgourmet.service.InsumoService;

@Controller
@RequestMapping("/insumos")
public class InsumoWebController {

    private final InsumoService insumoService;

    public InsumoWebController(InsumoService insumoService) {
        this.insumoService = insumoService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("insumos", insumoService.listar());
        return "insumos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("insumo", new Insumo());
        return "insumos/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("insumo", insumoService.buscar(id));
        return "insumos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Insumo insumo) {
        insumoService.guardar(insumo);
        return "redirect:/insumos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        insumoService.eliminar(id);
        return "redirect:/insumos";
    }
}
