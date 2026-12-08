package com.lucas.rpg_api.exception;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(PersonagemNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarPersonagemNaoEncontrado(
            PersonagemNaoEncontradoException erro) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensagem", erro.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarValidacao(
            MethodArgumentNotValidException erro) {
        Map<String, String> mensagens = new LinkedHashMap<>();

        for (var campo : erro.getBindingResult().getFieldErrors()) {
            mensagens.putIfAbsent(campo.getField(), campo.getDefaultMessage());
        }

        return ResponseEntity.badRequest().body(mensagens);
    }
}