package com.meufutebol.ranking.controller;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.service.CampeonatoService;
import com.meufutebol.ranking.service.RankingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collections;
import java.util.Optional;

@Controller
@RequestMapping("/ranking")
public class RankingController {

    private final RankingService rankingService;
    private final CampeonatoService campeonatoService;

    public RankingController(RankingService rankingService, CampeonatoService campeonatoService) {
        this.rankingService = rankingService;
        this.campeonatoService = campeonatoService;
    }

    @GetMapping
    public String ranking(Model model) {
        Optional<Campeonato> campeonatoOpt = campeonatoService.buscarMaisRecente();
        if (campeonatoOpt.isEmpty()) {
            model.addAttribute("campeonato", null);
            model.addAttribute("ranking", Collections.emptyList());
        } else {
            Campeonato campeonato = campeonatoOpt.get();
            model.addAttribute("campeonato", campeonato);
            model.addAttribute("ranking", rankingService.calcularRanking(campeonato));
        }
        return "ranking/index";
    }
}
