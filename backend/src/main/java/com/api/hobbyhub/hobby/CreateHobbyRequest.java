package com.api.hobbyhub.hobby;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateHobbyRequest(
    @NotBlank @Size(max = 100) String name,
    @NotNull Frequency frequency,
    @Size(max = 500)String descricao
) {
}