package com.meufutebol.ranking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "partida_jogadores")
public class PartidaJogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "partida_id")
    private Partida partida;

    @ManyToOne(optional = false)
    @JoinColumn(name = "jogador_id")
    private Jogador jogador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TimePartida time;

    @Column(nullable = false)
    private int pontosGanhos;

    public PartidaJogador() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Partida getPartida() { return partida; }
    public void setPartida(Partida partida) { this.partida = partida; }
    public Jogador getJogador() { return jogador; }
    public void setJogador(Jogador jogador) { this.jogador = jogador; }
    public TimePartida getTime() { return time; }
    public void setTime(TimePartida time) { this.time = time; }
    public int getPontosGanhos() { return pontosGanhos; }
    public void setPontosGanhos(int pontosGanhos) { this.pontosGanhos = pontosGanhos; }
}
