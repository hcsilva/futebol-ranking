package com.meufutebol.ranking.model;

public enum PosicaoJogador {

    GOLEIRO("Goleiro"),
    FIXO("Fixo"),
    ALA("Ala"),
    MEIO_CAMPO("Meio Campo"),
    ATACANTE("Atacante");

    private final String label;

    PosicaoJogador(String label) { this.label = label; }

    public String getLabel() { return label; }
}
