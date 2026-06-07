package com.meufutebol.ranking.controller;

import com.meufutebol.ranking.dto.RegistrarPartidaForm;
import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.ResultadoPartida;
import com.meufutebol.ranking.service.CampeonatoService;
import com.meufutebol.ranking.service.PartidaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/partidas")
public class PartidaController {

    private final PartidaService partidaService;
    private final CampeonatoService campeonatoService;

    public PartidaController(PartidaService partidaService, CampeonatoService campeonatoService) {
        this.partidaService = partidaService;
        this.campeonatoService = campeonatoService;
    }

    @GetMapping
    public String lista(Model model) {
        Optional<Campeonato> ativo = campeonatoService.buscarMaisRecente();
        model.addAttribute("campeonato", ativo.orElse(null));
        if (ativo.isPresent()) {
            model.addAttribute("partidas", partidaService.listarDetalhadoPorCampeonato(ativo.get()));
        }
        return "partidas/lista";
    }

    @PostMapping("/nova")
    public String registrar(@ModelAttribute RegistrarPartidaForm form, RedirectAttributes ra) {
        try {
            partidaService.registrar(form);
            ra.addFlashAttribute("sucesso", "Partida registrada com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/partidas";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes ra) {
        try {
            partidaService.excluir(id);
            ra.addFlashAttribute("sucesso", "Partida excluída com sucesso.");
        } catch (Exception e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/partidas";
    }

    @PostMapping("/{id}/resultado")
    public String editarResultado(@PathVariable Long id,
                                   @RequestParam String resultado,
                                   RedirectAttributes ra) {
        try {
            partidaService.editarResultado(id, ResultadoPartida.valueOf(resultado));
            ra.addFlashAttribute("sucesso", "Resultado atualizado com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/partidas";
    }
}
