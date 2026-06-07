package com.meufutebol.ranking.service;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.StatusCampeonato;
import com.meufutebol.ranking.repository.CampeonatoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class CampeonatoService {

    private final CampeonatoRepository campeonatoRepository;

    public CampeonatoService(CampeonatoRepository campeonatoRepository) {
        this.campeonatoRepository = campeonatoRepository;
    }

    public Optional<Campeonato> buscarAtivo() {
        return campeonatoRepository.findByStatus(StatusCampeonato.ATIVO);
    }

    public Optional<Campeonato> buscarMaisRecente() {
        return campeonatoRepository.findTopByOrderByIdDesc();
    }

    @Transactional
    public void criar(LocalDate dataInicio, LocalDate dataFim) {
        if (buscarAtivo().isPresent()) {
            throw new IllegalStateException("Já existe um campeonato ativo. Encerre-o antes de criar um novo.");
        }
        if (dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("A data de fim deve ser posterior à data de início.");
        }
        Campeonato c = new Campeonato();
        c.setDataInicio(dataInicio);
        c.setDataFim(dataFim);
        c.setStatus(StatusCampeonato.ATIVO);
        campeonatoRepository.save(c);
    }

    @Transactional
    public void encerrar() {
        Campeonato c = buscarAtivo()
                .orElseThrow(() -> new IllegalStateException("Nenhum campeonato ativo para encerrar"));
        c.setStatus(StatusCampeonato.ENCERRADO);
        campeonatoRepository.save(c);
    }
}
