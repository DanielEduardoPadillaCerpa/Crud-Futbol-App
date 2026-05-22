package com.quiz.app.controlador;

import com.quiz.app.entidades.*;
import com.quiz.app.repositorio.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/clubes")
public class ClubController {

    @Autowired private ClubRepository clubRepo;
    @Autowired private EntrenadorRepository entrenadorRepo;
    @Autowired private JugadorRepository jugadorRepo;
    @Autowired private AsociacionRepository asociacionRepo;
    @Autowired private CompeticionRepository competicionRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clubes", clubRepo.findAll());
        return "club/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("club", new Club());
        model.addAttribute("entrenadores", entrenadorRepo.findAll());
        model.addAttribute("jugadores", jugadorRepo.findAll());
        model.addAttribute("asociaciones", asociacionRepo.findAll());
        model.addAttribute("competiciones", competicionRepo.findAll());
        return "club/form";
    }

    @PostMapping("/guardar")
    public String guardar(
            @Valid @ModelAttribute("club") Club club,
            BindingResult result,
            @RequestParam(value = "competicionIds", required = false) List<Long> competicionIds,
            @RequestParam(value = "jugadorIds",    required = false) List<Long> jugadorIds,
            Model model,
            RedirectAttributes flash) {

        if (result.hasErrors()) {
            model.addAttribute("entrenadores",  entrenadorRepo.findAll());
            model.addAttribute("jugadores",     jugadorRepo.findAll());
            model.addAttribute("asociaciones",  asociacionRepo.findAll());
            model.addAttribute("competiciones", competicionRepo.findAll());
            return "club/form";
        }

        club.setCompeticiones(competicionIds != null
            ? competicionRepo.findAllById(competicionIds)
            : new ArrayList<>());

        club.setJugadores(jugadorIds != null
            ? jugadorRepo.findAllById(jugadorIds)
            : new ArrayList<>());

        clubRepo.save(club);
        flash.addFlashAttribute("exito", "Club guardado correctamente.");
        return "redirect:/clubes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("club",          clubRepo.findById(id).orElseThrow());
        model.addAttribute("entrenadores",  entrenadorRepo.findAll());
        model.addAttribute("jugadores",     jugadorRepo.findAll());
        model.addAttribute("asociaciones",  asociacionRepo.findAll());
        model.addAttribute("competiciones", competicionRepo.findAll());
        return "club/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        clubRepo.deleteById(id);
        flash.addFlashAttribute("exito", "Club eliminado.");
        return "redirect:/clubes";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("club", clubRepo.findById(id).orElseThrow());
        return "club/detalle";
    }
}