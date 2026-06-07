package com.meufutebol.ranking.service;

import com.meufutebol.ranking.dto.RankingItemDto;
import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.Jogador;
import com.meufutebol.ranking.model.PartidaJogador;
import com.meufutebol.ranking.model.ResultadoPartida;
import com.meufutebol.ranking.repository.PartidaJogadorRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RankingService {

    private final PartidaJogadorRepository partidaJogadorRepository;

    public RankingService(PartidaJogadorRepository partidaJogadorRepository) {
        this.partidaJogadorRepository = partidaJogadorRepository;
    }

    public List<RankingItemDto> calcularRanking(Campeonato campeonato) {
        List<PartidaJogador> registros = partidaJogadorRepository.findByPartidaCampeonato(campeonato);

        // índices: 0=pontos, 1=vitórias, 2=empates, 3=derrotas
        Map<Jogador, int[]> mapa = new LinkedHashMap<>();
        for (PartidaJogador pj : registros) {
            if (pj.getPartida().getResultado() == ResultadoPartida.PENDENTE) continue;
            mapa.computeIfAbsent(pj.getJogador(), k -> new int[]{0, 0, 0, 0});
            int[] v = mapa.get(pj.getJogador());
            v[0] += pj.getPontosGanhos();
            switch (pj.getPontosGanhos()) {
                case 3 -> v[1]++;
                case 1 -> v[2]++;
                case 0 -> v[3]++;
            }
        }

        List<Map.Entry<Jogador, int[]>> sorted = mapa.entrySet().stream()
                .sorted((a, b) -> {
                    int cmp = Integer.compare(b.getValue()[0], a.getValue()[0]);
                    if (cmp != 0) return cmp;
                    return Integer.compare(b.getValue()[1], a.getValue()[1]);
                })
                .collect(Collectors.toList());

        List<RankingItemDto> resultado = new ArrayList<>();
        for (int i = 0; i < sorted.size(); i++) {
            Map.Entry<Jogador, int[]> e = sorted.get(i);
            int[] v = e.getValue();
            resultado.add(new RankingItemDto(i + 1, e.getKey(), v[0], v[1], v[2], v[3]));
        }
        return resultado;
    }
}
