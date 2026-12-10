package com.api.hobbyhub.hobby;

public record HobbyResponse(
    Long id,
    String name,
    Frequency frequency,
    String descricao
) {
}
