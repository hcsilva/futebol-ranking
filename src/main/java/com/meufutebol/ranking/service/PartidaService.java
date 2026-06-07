package com.meufutebol.ranking.service;

import com.meufutebol.ranking.dto.PartidaDetalheDto;
import com.meufutebol.ranking.dto.RegistrarPartidaForm;
import com.meufutebol.ranking.model.*;
import com.meufutebol.ranking.repository.JogadorRepository;
import com.meufutebol.ranking.repository.PartidaJogadorRepository;
import com.meufutebol.ranking.repository.PartidaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final PartidaJogadorRepository partidaJogadorRepository;
    private final JogadorRepository jogadorRepository;
    private final CampeonatoService campeonatoService;

    public PartidaService(PartidaRepository partidaRepository,
                          PartidaJogadorRepository partidaJogadorRepository,
                          JogadorRepository jogadorRepository,
                          CampeonatoService campeonatoService) {
        this.partidaRepository = partidaRepository;
        this.partidaJogadorRepository = partidaJogadorRepository;
        this.jogadorRepository = jogadorRepository;
        this.campeonatoService = campeonatoService;
    }

    public List<Partida> listarPorCampeonato(Campeonato campeonato) {
        return partidaRepository.findByCampeonatoOrderByDataPartidaDesc(campeonato);
    }

    public List<PartidaDetalheDto> listarDetalhadoPorCampeonato(Campeonato campeonato) {
        return listarPorCampeonato(campeonato).stream().map(p -> {
            List<PartidaJogador> pjs = partidaJogadorRepository.findByPartidaId(p.getId());
            List<Jogador> timeA = pjs.stream()
                    .filter(pj -> pj.getTime() == TimePartida.A)
                    .map(PartidaJogador::getJogador)
                    .collect(Collectors.toList());
            List<Jogador> timeB = pjs.stream()
                    .filter(pj -> pj.getTime() == TimePartida.B)
                    .map(PartidaJogador::getJogador)
                    .collect(Collectors.toList());
            return new PartidaDetalheDto(p, timeA, timeB);
        }).collect(Collectors.toList());
    }

    public long contarPorCampeonato(Campeonato campeonato) {
        return partidaRepository.countByCampeonato(campeonato);
    }

    @Transactional
    public void registrar(RegistrarPartidaForm form) {
        Campeonato campeonato = campeonatoService.buscarAtivo()
                .orElseThrow(() -> new IllegalStateException("Nenhum campeonato ativo. Crie um campeonato primeiro."));

        List<Long> timeA = form.getTimeA();
        List<Long> timeB = form.getTimeB();

        if (timeA == null || timeA.isEmpty()) {
            throw new IllegalArgumentException("O Time A não pode estar vazio.");
        }
        if (timeB == null || timeB.isEmpty()) {
            throw new IllegalArgumentException("O Time B não pode estar vazio.");
        }

        Set<Long> intersecao = new HashSet<>(timeA);
        intersecao.retainAll(new HashSet<>(timeB));
        if (!intersecao.isEmpty()) {
            throw new IllegalArgumentException("Um jogador não pode estar nos dois times na mesma partida.");
        }

        ResultadoPartida resultado = (form.getResultado() != null && !form.getResultado().isBlank())
                ? ResultadoPartida.valueOf(form.getResultado())
                : ResultadoPartida.PENDENTE;

        Partida partida = new Partida();
        partida.setCampeonato(campeonato);
        partida.setDataPartida(form.getDataPartida() != null ? form.getDataPartida() : LocalDate.now());
        partida.setResultado(resultado);
        partida = partidaRepository.save(partida);

        for (Long id : timeA) {
            salvarPartidaJogador(partida, id, TimePartida.A, pontosTimeA(resultado));
        }
        for (Long id : timeB) {
            salvarPartidaJogador(partida, id, TimePartida.B, pontosTimeB(resultado));
        }
    }

    @Transactional
    public void excluir(Long partidaId) {
        if (!partidaRepository.existsById(partidaId)) {
            throw new IllegalArgumentException("Partida não encontrada.");
        }
        partidaJogadorRepository.deleteAll(partidaJogadorRepository.findByPartidaId(partidaId));
        partidaRepository.deleteById(partidaId);
    }

    @Transactional
    public void editarResultado(Long partidaId, ResultadoPartida novoResultado) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new IllegalArgumentException("Partida não encontrada."));
        partida.setResultado(novoResultado);
        partidaRepository.save(partida);

        List<PartidaJogador> pjs = partidaJogadorRepository.findByPartidaId(partidaId);
        for (PartidaJogador pj : pjs) {
            int pontos = pj.getTime() == TimePartida.A
                    ? pontosTimeA(novoResultado)
                    : pontosTimeB(novoResultado);
            pj.setPontosGanhos(pontos);
            partidaJogadorRepository.save(pj);
        }
    }

    private void salvarPartidaJogador(Partida partida, Long jogadorId, TimePartida time, int pontos) {
        Jogador jogador = jogadorRepository.findById(jogadorId)
                .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + jogadorId));
        PartidaJogador pj = new PartidaJogador();
        pj.setPartida(partida);
        pj.setJogador(jogador);
        pj.setTime(time);
        pj.setPontosGanhos(pontos);
        partidaJogadorRepository.save(pj);
    }

    private int pontosTimeA(ResultadoPartida r) {
        return switch (r) {
            case VITORIA_A -> 3;
            case EMPATE -> 1;
            case VITORIA_B, PENDENTE -> 0;
        };
    }

    private int pontosTimeB(ResultadoPartida r) {
        return switch (r) {
            case VITORIA_B -> 3;
            case EMPATE -> 1;
            case VITORIA_A, PENDENTE -> 0;
        };
    }
}
