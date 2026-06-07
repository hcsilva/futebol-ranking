package com.meufutebol.ranking.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public class RegistrarPartidaForm {

    private List<Long> timeA;
    private List<Long> timeB;
    private String resultado;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataPartida;

    public RegistrarPartidaForm() {}

    public List<Long> getTimeA() { return timeA; }
    public void setTimeA(List<Long> timeA) { this.timeA = timeA; }
    public List<Long> getTimeB() { return timeB; }
    public void setTimeB(List<Long> timeB) { this.timeB = timeB; }
    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }
    public LocalDate getDataPartida() { return dataPartida; }
    public void setDataPartida(LocalDate dataPartida) { this.dataPartida = dataPartida; }
}
