package com.meufutebol.ranking.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "partidas")
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "campeonato_id")
    private Campeonato campeonato;

    @Column(nullable = false)
    private LocalDate dataPartida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResultadoPartida resultado;

    public Partida() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Campeonato getCampeonato() { return campeonato; }
    public void setCampeonato(Campeonato campeonato) { this.campeonato = campeonato; }
    public LocalDate getDataPartida() { return dataPartida; }
    public void setDataPartida(LocalDate dataPartida) { this.dataPartida = dataPartida; }
    public ResultadoPartida getResultado() { return resultado; }
    public void setResultado(ResultadoPartida resultado) { this.resultado = resultado; }
}
