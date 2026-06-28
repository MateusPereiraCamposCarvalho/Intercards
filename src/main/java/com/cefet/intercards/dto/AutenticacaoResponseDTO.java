package com.cefet.intercards.dto;

import com.cefet.intercards.entity.TipoUsuario;
import com.cefet.intercards.entity.Usuario;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AutenticacaoResponseDTO {

    private Long id;
    private String login;
    private TipoUsuario tipoUsuario;

    public AutenticacaoResponseDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.login = usuario.getLogin();
        this.tipoUsuario = usuario.getTipoUsuario();
    }
}