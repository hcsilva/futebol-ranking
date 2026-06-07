package com.meufutebol.ranking.dto;

import com.meufutebol.ranking.model.Jogador;
import com.meufutebol.ranking.model.Partida;

import java.util.List;

public record PartidaDetalheDto(
        Partida partida,
        List<Jogador> timeA,
        List<Jogador> timeB
) {}
