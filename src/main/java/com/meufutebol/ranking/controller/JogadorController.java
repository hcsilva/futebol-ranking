package com.meufutebol.ranking.controller;

import com.meufutebol.ranking.model.PosicaoJogador;
import com.meufutebol.ranking.service.JogadorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/jogadores")
public class JogadorController {

    private final JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("jogadores", jogadorService.listar());
        model.addAttribute("posicoes", PosicaoJogador.values());
        return "jogadores/lista";
    }

    @PostMapping("/novo")
    public String novo(@RequestParam String nome,
                       @RequestParam(required = false) PosicaoJogador posicao,
                       @RequestParam(required = false) PosicaoJogador posicao2,
                       RedirectAttributes ra) {
        try {
            jogadorService.salvar(nome, posicao, posicao2);
            ra.addFlashAttribute("sucesso", "Jogador \"" + nome.trim() + "\" cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/jogadores";
    }

    @PostMapping("/{id}/remover")
    public String remover(@PathVariable Long id, RedirectAttributes ra) {
        try {
            jogadorService.remover(id);
            ra.addFlashAttribute("sucesso", "Jogador removido.");
        } catch (IllegalStateException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/jogadores";
    }
}
