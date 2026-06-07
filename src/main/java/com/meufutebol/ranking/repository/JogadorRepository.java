package com.meufutebol.ranking.repository;

import com.meufutebol.ranking.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JogadorRepository extends JpaRepository<Jogador, Long> {
    Optional<Jogador> findByNomeIgnoreCase(String nome);
    List<Jogador> findAllByOrderByNomeAsc();
}
