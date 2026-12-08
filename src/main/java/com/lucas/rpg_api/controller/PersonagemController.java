package com.lucas.rpg_api.controller;


import com.lucas.rpg_api.dto.AtualizaPersonagem;
import com.lucas.rpg_api.dto.AtualizaPersonagem;
import com.lucas.rpg_api.dto.AtualizaPersonagemParcial;
import com.lucas.rpg_api.dto.CadastroPersonagem;
import com.lucas.rpg_api.entities.Personagem;
import com.lucas.rpg_api.service.PersonagemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService service;

    // É aqui no Controller que você injeta o Service
    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Personagem> cadastrar(@Valid @RequestBody CadastroPersonagem dados) {
        Personagem salvo = service.Cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
    @GetMapping
    public List<Personagem> listarPersonagens() {
        return service.listar();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Personagem> buscarPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Personagem> atualizar(
            @PathVariable("id") Long id,
            @Valid @RequestBody AtualizaPersonagem dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Personagem> atualizarParcial(
            @PathVariable("id") Long id,
            @Valid @RequestBody AtualizaPersonagemParcial dados) {
        return ResponseEntity.ok(service.atualizarParcial(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable("id") Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

}

