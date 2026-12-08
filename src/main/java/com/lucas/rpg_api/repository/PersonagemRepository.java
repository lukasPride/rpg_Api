package com.lucas.rpg_api.repository;
import com.lucas.rpg_api.entities.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonagemRepository extends JpaRepository<Personagem, Long> {
}