package com.lucas.rpg_api.service;

import com.lucas.rpg_api.dto.CadastroUsuario;
import com.lucas.rpg_api.entities.Usuario;
import com.lucas.rpg_api.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario cadastrar(CadastroUsuario dados) {
        String senhaComHash = encoder.encode(dados.senha());
        Usuario usuario = new Usuario(dados.nome(), senhaComHash, dados.email());
        return repository.save(usuario);
    }
}