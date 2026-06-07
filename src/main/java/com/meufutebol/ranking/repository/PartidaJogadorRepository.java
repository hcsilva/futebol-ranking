package com.meufutebol.ranking.repository;

import com.meufutebol.ranking.model.Campeonato;
import com.meufutebol.ranking.model.PartidaJogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PartidaJogadorRepository extends JpaRepository<PartidaJogador, Long> {
    List<PartidaJogador> findByPartidaCampeonato(Campeonato campeonato);
    boolean existsByJogadorId(Long jogadorId);

    @Query("SELECT pj FROM PartidaJogador pj WHERE pj.partida.id = :partidaId")
    List<PartidaJogador> findByPartidaId(@Param("partidaId") Long partidaId);
}
