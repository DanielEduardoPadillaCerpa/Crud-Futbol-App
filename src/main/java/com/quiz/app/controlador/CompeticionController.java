package com.quiz.app.controlador;


import com.quiz.app.entidades.Competicion;
import com.quiz.app.repositorio.CompeticionRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/competiciones")
public class CompeticionController {

    @Autowired
    private CompeticionRepository repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("competiciones", repo.findAll());
        return "competicion/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("competicion", new Competicion());
        return "competicion/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("competicion") Competicion c,
                          BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "competicion/form";
        repo.save(c);
        flash.addFlashAttribute("exito", "Competición guardada.");
        return "redirect:/competiciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("competicion", repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id)));
        return "competicion/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        repo.deleteById(id);
        flash.addFlashAttribute("exito", "Competición eliminada.");
        return "redirect:/competiciones";
    }
}