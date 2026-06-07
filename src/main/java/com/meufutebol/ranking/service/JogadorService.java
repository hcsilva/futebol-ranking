package com.meufutebol.ranking.service;

import com.meufutebol.ranking.model.Jogador;
import com.meufutebol.ranking.model.PosicaoJogador;
import com.meufutebol.ranking.repository.JogadorRepository;
import com.meufutebol.ranking.repository.PartidaJogadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JogadorService {

    private final JogadorRepository jogadorRepository;
    private final PartidaJogadorRepository partidaJogadorRepository;

    public JogadorService(JogadorRepository jogadorRepository, PartidaJogadorRepository partidaJogadorRepository) {
        this.jogadorRepository = jogadorRepository;
        this.partidaJogadorRepository = partidaJogadorRepository;
    }

    public List<Jogador> listar() {
        return jogadorRepository.findAllByOrderByNomeAsc();
    }

    @Transactional
    public void salvar(String nome, PosicaoJogador posicao, PosicaoJogador posicao2) {
        String nomeTrimado = nome == null ? "" : nome.trim();
        if (nomeTrimado.isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (jogadorRepository.findByNomeIgnoreCase(nomeTrimado).isPresent()) {
            throw new IllegalArgumentException("Já existe um jogador com o nome \"" + nomeTrimado + "\"");
        }
        if (posicao != null && posicao.equals(posicao2)) {
            throw new IllegalArgumentException("As duas posições não podem ser iguais");
        }
        jogadorRepository.save(new Jogador(nomeTrimado, posicao, posicao2 != null ? posicao2 : null));
    }

    @Transactional
    public void remover(Long id) {
        if (partidaJogadorRepository.existsByJogadorId(id)) {
            throw new IllegalStateException("Este jogador já participou de partidas e não pode ser removido");
        }
        jogadorRepository.deleteById(id);
    }
}
