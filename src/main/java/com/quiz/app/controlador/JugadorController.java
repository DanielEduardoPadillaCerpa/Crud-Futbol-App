package com.quiz.app.controlador;


import com.quiz.app.entidades.Jugador;
import com.quiz.app.repositorio.JugadorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/jugadores")
public class JugadorController {

    @Autowired
    private JugadorRepository repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("jugadores", repo.findAll());
        return "jugador/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("jugador", new Jugador());
        return "jugador/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("jugador") Jugador j,
                          BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) return "jugador/form";
        repo.save(j);
        flash.addFlashAttribute("exito", "Jugador guardado.");
        return "redirect:/jugadores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("jugador", repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id)));
        return "jugador/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        repo.deleteById(id);
        flash.addFlashAttribute("exito", "Jugador eliminado.");
        return "redirect:/jugadores";
    }
}