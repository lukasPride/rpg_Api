package com.lucas.rpg_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AtualizaPersonagem(
        @NotBlank String nome,
        @NotNull @Min(1) Integer nivel,
        @NotNull @Min(0) Integer xp
) {
}