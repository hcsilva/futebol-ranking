package com.meufutebol.ranking.controller;

import com.meufutebol.ranking.service.JogadorService;
import com.meufutebol.ranking.service.MontarTimesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/montar-times")
public class MontarTimesController {

    private final JogadorService jogadorService;
    private final MontarTimesService montarTimesService;

    public MontarTimesController(JogadorService jogadorService, MontarTimesService montarTimesService) {
        this.jogadorService = jogadorService;
        this.montarTimesService = montarTimesService;
    }

    @GetMapping
    public String form(Model model) {
        model.addAttribute("jogadores", jogadorService.listar());
        return "times/montar";
    }

    @PostMapping
    public String gerar(@RequestParam(required = false) List<Long> selecionados,
                        @RequestParam(defaultValue = "auto") String modo,
                        Model model) {
        var todos = jogadorService.listar();
        model.addAttribute("jogadores", todos);
        model.addAttribute("selecionados", selecionados != null ? selecionados : List.of());

        if (selecionados == null || selecionados.size() < 2) {
            model.addAttribute("erro", "Selecione ao menos 2 jogadores.");
            return "times/montar";
        }

        var escolhidos = todos.stream()
                .filter(j -> selecionados.contains(j.getId()))
                .collect(Collectors.toList());

        if ("manual".equals(modo)) {
            model.addAttribute("timeA", List.of());
            model.addAttribute("timeB", List.of());
            model.addAttribute("pool", escolhidos);
        } else {
            var resultado = montarTimesService.montarTimes(escolhidos);
            model.addAttribute("timeA", resultado.timeA());
            model.addAttribute("timeB", resultado.timeB());
        }
        return "times/montar";
    }
}
