package com.meufutebol.ranking.dto;

import com.meufutebol.ranking.model.Jogador;

public class RankingItemDto {

    private int posicao;
    private Jogador jogador;
    private int pontos;
    private int vitorias;
    private int empates;
    private int derrotas;

    public RankingItemDto(int posicao, Jogador jogador, int pontos, int vitorias, int empates, int derrotas) {
        this.posicao = posicao;
        this.jogador = jogador;
        this.pontos = pontos;
        this.vitorias = vitorias;
        this.empates = empates;
        this.derrotas = derrotas;
    }

    public int getPosicao() { return posicao; }
    public Jogador getJogador() { return jogador; }
    public int getPontos() { return pontos; }
    public int getVitorias() { return vitorias; }
    public int getEmpates() { return empates; }
    public int getDerrotas() { return derrotas; }
}
