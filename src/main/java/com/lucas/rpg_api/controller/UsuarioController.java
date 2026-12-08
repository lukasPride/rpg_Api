package com.lucas.rpg_api.controller;

import com.lucas.rpg_api.dto.CadastroUsuario;
import com.lucas.rpg_api.entities.Usuario;
import com.lucas.rpg_api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Usuario> cadastrar(@Valid @RequestBody CadastroUsuario dados) {
        Usuario usuario = service.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
}