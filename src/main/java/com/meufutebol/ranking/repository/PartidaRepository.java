package com.meufutebol.ranking.repository;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByCampeonatoOrderByDataPartidaDesc(Campeonato campeonato);
    long countByCampeonato(Campeonato campeonato);
}
