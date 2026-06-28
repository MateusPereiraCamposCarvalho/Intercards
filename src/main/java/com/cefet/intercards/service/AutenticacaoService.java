package com.cefet.intercards.service;

import org.springframework.stereotype.Service;

import com.cefet.intercards.dto.AutenticacaoRequestDTO;
import com.cefet.intercards.dto.AutenticacaoResponseDTO;
import com.cefet.intercards.entity.Usuario;
import com.cefet.intercards.repository.UsuarioRepository;

@Service
public class AutenticacaoService {

    private UsuarioRepository usuarioRepository;

    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public AutenticacaoResponseDTO autenticar(AutenticacaoRequestDTO dto) {
        boolean usuarioExiste = usuarioRepository.existsByLogin(dto.getLogin());

        if (!usuarioExiste) {
            throw new RuntimeException("Usuário não encontrado");
        }

        Usuario usuario = usuarioRepository.findByLoginAndSenha(dto.getLogin(), dto.getSenha());

        if (usuario == null) {
            throw new RuntimeException("Senha incorreta");
        }

        return new AutenticacaoResponseDTO();
    }
    
    
}
