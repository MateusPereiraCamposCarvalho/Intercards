package com.cefet.intercards.dto;

import com.cefet.intercards.entity.TipoUsuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UsuarioRequestDTO {

    @NotBlank(message = "O campo login é obrigatório")
    private String login;

    @NotNull(message = "O campo senha é obrigatório")
    private String senha;

    @NotNull(message = "O campo tipoUsuario é obrigatório")
    private TipoUsuario tipoUsuario;


}