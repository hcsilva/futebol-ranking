package com.meufutebol.ranking.controller;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.service.CampeonatoService;
import com.meufutebol.ranking.service.PartidaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/campeonato")
public class CampeonatoController {

    private final CampeonatoService campeonatoService;
    private final PartidaService partidaService;

    public CampeonatoController(CampeonatoService campeonatoService, PartidaService partidaService) {
        this.campeonatoService = campeonatoService;
        this.partidaService = partidaService;
    }

    @GetMapping
    public String index(Model model) {
        Optional<Campeonato> ativo = campeonatoService.buscarAtivo();
        model.addAttribute("campeonato", ativo.orElse(null));
        if (ativo.isPresent()) {
            model.addAttribute("totalPartidas", partidaService.contarPorCampeonato(ativo.get()));
        }
        return "campeonato/index";
    }

    @PostMapping("/novo")
    public String novo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim,
            RedirectAttributes ra) {
        try {
            campeonatoService.criar(dataInicio, dataFim);
            ra.addFlashAttribute("sucesso", "Campeonato criado com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/campeonato";
    }

    @PostMapping("/encerrar")
    public String encerrar(RedirectAttributes ra) {
        try {
            campeonatoService.encerrar();
            ra.addFlashAttribute("sucesso", "Campeonato encerrado! Confira o ranking final.");
        } catch (Exception e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/ranking";
    }
}
