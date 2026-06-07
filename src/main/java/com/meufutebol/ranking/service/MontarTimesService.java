package com.meufutebol.ranking.service;

import com.meufutebol.ranking.model.Jogador;
import com.meufutebol.ranking.model.PosicaoJogador;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static com.meufutebol.ranking.model.PosicaoJogador.*;

@Service
public class MontarTimesService {

    public record Resultado(List<Jogador> timeA, List<Jogador> timeB) {}

    // Formação ideal por time: 1 GK, 1 fixo, 2 alas, 2 meios, 1 atacante
    public Resultado montarTimes(List<Jogador> jogadores) {
        List<Jogador> goleiros   = shuffled(porPosicao(jogadores, GOLEIRO));
        List<Jogador> fixos      = shuffled(porPosicao(jogadores, FIXO));
        List<Jogador> alas       = shuffled(porPosicao(jogadores, ALA));
        List<Jogador> meios      = shuffled(porPosicao(jogadores, MEIO_CAMPO));
        List<Jogador> atacantes  = shuffled(porPosicao(jogadores, ATACANTE));
        List<Jogador> semPosicao = shuffled(jogadores.stream()
                .filter(j -> j.getPosicao() == null)
                .collect(Collectors.toCollection(ArrayList::new)));

        List<Jogador> timeA   = new ArrayList<>();
        List<Jogador> timeB   = new ArrayList<>();
        List<Jogador> overflow = new ArrayList<>();

        // Goleiros: 1 por time — nunca dois no mesmo time
        distribuir(goleiros, 1, 1, timeA, timeB, overflow);

        // Demais posições
        distribuir(fixos,    1, 1, timeA, timeB, overflow);
        distribuir(alas,     2, 2, timeA, timeB, overflow);
        distribuir(meios,    2, 2, timeA, timeB, overflow);
        distribuir(atacantes,1, 1, timeA, timeB, overflow);

        // Overflow: jogadores excedentes + sem posição
        overflow.addAll(semPosicao);
        Collections.shuffle(overflow);

        for (Jogador j : overflow) {
            if (j.getPosicao() == GOLEIRO) {
                // Respeita a regra: goleiro só vai para um time que ainda não tem goleiro
                boolean aTemGK = timeA.stream().anyMatch(p -> p.getPosicao() == GOLEIRO);
                boolean bTemGK = timeB.stream().anyMatch(p -> p.getPosicao() == GOLEIRO);
                if (!aTemGK) { timeA.add(j); continue; }
                if (!bTemGK) { timeB.add(j); continue; }
                // Ambos já têm goleiro: distribui para equilibrar tamanho
            }
            if (timeA.size() <= timeB.size()) timeA.add(j);
            else timeB.add(j);
        }

        return new Resultado(timeA, timeB);
    }

    private List<Jogador> porPosicao(List<Jogador> jogadores, PosicaoJogador posicao) {
        return jogadores.stream()
                .filter(j -> posicao == j.getPosicao())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private List<Jogador> shuffled(List<Jogador> lista) {
        Collections.shuffle(lista);
        return lista;
    }

    private void distribuir(List<Jogador> jogadores, int qtdA, int qtdB,
                             List<Jogador> timeA, List<Jogador> timeB, List<Jogador> overflow) {
        int i = 0;
        for (int k = 0; k < qtdA && i < jogadores.size(); k++, i++) timeA.add(jogadores.get(i));
        for (int k = 0; k < qtdB && i < jogadores.size(); k++, i++) timeB.add(jogadores.get(i));
        while (i < jogadores.size()) overflow.add(jogadores.get(i++));
    }
}
