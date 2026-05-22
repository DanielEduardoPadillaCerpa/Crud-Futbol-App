package com.quiz.app.controlador;


import com.quiz.app.entidades.Asociacion;
import com.quiz.app.repositorio.AsociacionRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/asociaciones")
public class AsociacionController {

    @Autowired
    private AsociacionRepository repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("asociaciones", repo.findAll());
        return "asociacion/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("asociacion", new Asociacion());
        return "asociacion/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("asociacion") Asociacion a,
                          BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "asociacion/form";
        repo.save(a);
        flash.addFlashAttribute("exito", "Asociación guardada.");
        return "redirect:/asociaciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("asociacion", repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id)));
        return "asociacion/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        repo.deleteById(id);
        flash.addFlashAttribute("exito", "Asociación eliminada.");
        return "redirect:/asociaciones";
    }
}