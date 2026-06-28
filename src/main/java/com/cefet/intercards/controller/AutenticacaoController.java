package com.cefet.intercards.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cefet.intercards.dto.AutenticacaoRequestDTO;
import com.cefet.intercards.dto.AutenticacaoResponseDTO;
import com.cefet.intercards.service.AutenticacaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
@Tag(name = "Autenticação")
public class AutenticacaoController {

    @Autowired
    private AutenticacaoService autenticacaoService;

    @PostMapping
    @Operation(summary = "Realizar autenticação do usuário")
    public ResponseEntity<AutenticacaoResponseDTO> autenticar(
            @Valid @RequestBody AutenticacaoRequestDTO dto) {

        AutenticacaoResponseDTO response = autenticacaoService.autenticar(dto);

        return ResponseEntity.ok(response);
    }
}