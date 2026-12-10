package com.api.hobbyhub.hobby;

public record CreateHobbyRequest(
    String name,
    Frequency frequency,
    String descricao
) {
}