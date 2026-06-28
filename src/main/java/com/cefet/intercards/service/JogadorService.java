package com.cefet.intercards.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cefet.intercards.dto.JogadorRequestDTO;
import com.cefet.intercards.dto.JogadorResponseDTO;
import com.cefet.intercards.entity.Equipe;
import com.cefet.intercards.entity.Jogador;
import com.cefet.intercards.exception.BusinessException;
import com.cefet.intercards.exception.ResourceNotFoundException;
import com.cefet.intercards.repository.EquipeRepository;
import com.cefet.intercards.repository.JogadorRepository;

@Service
public class JogadorService {

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private EquipeRepository equipeRepository;

    @Transactional(readOnly = true)
    public List<JogadorResponseDTO> listar() {
        List<Jogador> jogadores = jogadorRepository.findAll();
        return jogadores.stream().map(JogadorResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public JogadorResponseDTO buscarPorId(Long id) {
    	Jogador jogador = jogadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jogador nao encontrado. Id: " + id));

        return new JogadorResponseDTO(jogador);
    }

    @Transactional
    public JogadorResponseDTO inserir(JogadorRequestDTO dto) {

        if (jogadorRepository.existsByNumeroAndEquipeId(dto.getNumero(), dto.getEquipeId())) {
            throw new BusinessException("Ja existe um jogador com esse numero nessa equipe.");
        }

        Equipe equipe = equipeRepository.findById(dto.getEquipeId())
                .orElseThrow(() -> new ResourceNotFoundException("Equipe nao encontrada. Id: " + dto.getEquipeId()));

        validarLimiteJogadores(equipe);

    	Jogador jogador = new Jogador();
    	jogador.setNome(dto.getNome());
    	jogador.setNumero(dto.getNumero());
    	jogador.setEquipe(equipe);
        jogador.setUrlImagem(dto.getUrlImagem());

        return new JogadorResponseDTO(jogadorRepository.save(jogador));
    }
    
    @Transactional
    public JogadorResponseDTO atualizar(Long id, JogadorRequestDTO dto) {

    	Jogador jogador = jogadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Jogador nao encontrado. Id: " + id));

        if (jogadorRepository.existsByNumeroAndEquipeIdAndIdNot(dto.getNumero(), dto.getEquipeId(), id)) {
            throw new BusinessException("Ja existe um jogador com esse numero nessa equipe.");
        }

        Equipe equipe = equipeRepository.findById(dto.getEquipeId())
                .orElseThrow(() -> new ResourceNotFoundException("Equipe nao encontrada. Id: " + dto.getEquipeId()));

        if (!jogador.getEquipe().getId().equals(dto.getEquipeId())) {
            validarLimiteJogadores(equipe);
        }
        
        jogador.setNome(dto.getNome());
    	jogador.setNumero(dto.getNumero());
    	jogador.setEquipe(equipe);
        jogador.setUrlImagem(dto.getUrlImagem());
        return new JogadorResponseDTO(jogadorRepository.save(jogador));
    }    

    @Transactional
    public void excluir(Long id) {
        if (!jogadorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Jogador nao encontrado com ID: " + id);
        }

        jogadorRepository.deleteById(id);
    }

    private void validarLimiteJogadores(Equipe equipe) {
        long totalJogadores = jogadorRepository.countByEquipeId(equipe.getId());
        Integer limiteJogadores = equipe.getModalidade().getLimiteJogadores();

        if (totalJogadores >= limiteJogadores) {
            throw new BusinessException("Limite de jogadores da modalidade atingido para essa equipe.");
        }
    }
}
