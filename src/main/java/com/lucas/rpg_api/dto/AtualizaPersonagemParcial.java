package com.lucas.rpg_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

public record AtualizaPersonagemParcial(
        @Pattern(regexp = "(?s).*\\S.*", message = "O nome não pode ficar em branco.")
        String nome,
        @Min(1) Integer nivel,
        @Min(0) Integer xp
) {
}