package com.meufutebol.ranking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jogadores")
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Enumerated(EnumType.STRING)
    private PosicaoJogador posicao;

    @Enumerated(EnumType.STRING)
    private PosicaoJogador posicao2;

    public Jogador() {}

    public Jogador(String nome, PosicaoJogador posicao, PosicaoJogador posicao2) {
        this.nome = nome;
        this.posicao = posicao;
        this.posicao2 = posicao2;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public PosicaoJogador getPosicao() { return posicao; }
    public void setPosicao(PosicaoJogador posicao) { this.posicao = posicao; }
    public PosicaoJogador getPosicao2() { return posicao2; }
    public void setPosicao2(PosicaoJogador posicao2) { this.posicao2 = posicao2; }

    /** Retorna as posições formatadas para exibição: "(Goleiro)", "(Ala, Fixo)", ou "" */
    public String getPosicaoDisplay() {
        if (posicao == null) return "";
        if (posicao2 == null) return "(" + posicao.getLabel() + ")";
        return "(" + posicao.getLabel() + ", " + posicao2.getLabel() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Jogador)) return false;
        Jogador j = (Jogador) o;
        return id != null && id.equals(j.id);
    }

    @Override
    public int hashCode() { return id == null ? 0 : id.hashCode(); }
}
