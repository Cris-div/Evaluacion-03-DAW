package pe.edu.tecsup.lab03.saborgourmet.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.lab03.saborgourmet.entity.Plato;
import pe.edu.tecsup.lab03.saborgourmet.service.PlatoService;

@Controller
@RequestMapping("/platos")
public class PlatoWebController {

    private final PlatoService platoService;

    public PlatoWebController(PlatoService platoService) {
        this.platoService = platoService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("platos", platoService.listar());
        return "platos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("plato", new Plato());
        return "platos/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("plato", platoService.buscarPorId(id));
        return "platos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Plato plato) {
        platoService.guardar(plato);
        return "redirect:/platos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        platoService.eliminar(id);
        return "redirect:/platos";
    }
}
