package com.lucas.rpg_api.exception;

public class PersonagemNaoEncontradoException extends RuntimeException {

    public PersonagemNaoEncontradoException(Long id) {
        super("Personagem com ID " + id + " não encontrado.");
    }
}