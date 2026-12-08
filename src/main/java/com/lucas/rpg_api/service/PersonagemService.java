package com.lucas.rpg_api.service;

import com.lucas.rpg_api.dto.AtualizaPersonagem;
import com.lucas.rpg_api.dto.AtualizaPersonagem;
import com.lucas.rpg_api.dto.AtualizaPersonagemParcial;
import com.lucas.rpg_api.dto.CadastroPersonagem;
import com.lucas.rpg_api.entities.Personagem;
import com.lucas.rpg_api.entities.Usuario;
import com.lucas.rpg_api.exception.PersonagemNaoEncontradoException;
import com.lucas.rpg_api.repository.PersonagemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.lucas.rpg_api.repository.UsuarioRepository;
import java.util.Optional;
import java.util.List;

@Service
public class PersonagemService {

    private final PersonagemRepository repository;
    private final UsuarioRepository usuarioRepository;

    public PersonagemService(
            PersonagemRepository repository,
            UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    public Personagem Cadastrar(CadastroPersonagem dados) {
        Usuario usuario = usuarioRepository.findById(dados.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuário não encontrado."));

        Personagem personagem = new Personagem(dados.nome(), 1, 0, usuario);
        return repository.save(personagem);
    }
    public List<Personagem> listar(){
        return repository.findAll();
    }
    public Personagem buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PersonagemNaoEncontradoException(id));
    }
    public Personagem atualizar(Long id, AtualizaPersonagem dados) {
        Personagem personagem = buscarPorId(id);
        personagem.setNome(dados.nome());
        personagem.setNivel(dados.nivel());
        personagem.setXp(dados.xp());
        return repository.save(personagem);
    }
    public Personagem atualizarParcial(Long id, AtualizaPersonagemParcial dados) {
        Personagem personagem = buscarPorId(id);

        if (dados.nome() != null) {
            personagem.setNome(dados.nome());
        }
        if (dados.nivel() != null) {
            personagem.setNivel(dados.nivel());
        }
        if (dados.xp() != null) {
            personagem.setXp(dados.xp());
        }

        return repository.save(personagem);
    }
    public void excluir(Long id) {
        Personagem personagem = buscarPorId(id);
        repository.delete(personagem);
    }


 }