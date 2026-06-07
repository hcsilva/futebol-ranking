package com.meufutebol.ranking.repository;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.StatusCampeonato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CampeonatoRepository extends JpaRepository<Campeonato, Long> {
    Optional<Campeonato> findByStatus(StatusCampeonato status);
    Optional<Campeonato> findTopByOrderByIdDesc();
}
