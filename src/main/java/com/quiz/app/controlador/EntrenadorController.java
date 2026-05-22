package com.quiz.app.controlador;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.quiz.app.entidades.Entrenador;
import com.quiz.app.repositorio.EntrenadorRepository;

@Controller
@RequestMapping("/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorRepository repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entrenadores", repo.findAll());
        return "entrenador/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "entrenador/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("entrenador") Entrenador e,
                          BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "entrenador/form";
        repo.save(e);
        flash.addFlashAttribute("exito", "Entrenador guardado.");
        return "redirect:/entrenadores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("entrenador", repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id)));
        return "entrenador/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        repo.deleteById(id);
        flash.addFlashAttribute("exito", "Entrenador eliminado.");
        return "redirect:/entrenadores";
    }
}