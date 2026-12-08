package com.lucas.rpg_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CadastroPersonagem(
        @NotBlank(message = "O nome do personagem é obrigatório.")
        String nome,

        @NotNull(message = "O ID do usuário é obrigatório.")
        Long usuarioId
) {
}
