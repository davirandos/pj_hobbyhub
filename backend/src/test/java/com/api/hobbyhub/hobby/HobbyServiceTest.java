package com.api.hobbyhub.hobby;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.beans.Transient;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HobbyServiceTest {
    @Mock HobbyRepository repository;
    @InjectMocks HobbyService service;

    @Test
    void deveCriarHobby() {
        var request = new CreateHobbyRequest("Violão", Frequency.WEEKLY, "Tocar violão");
        when(repository.save(any(Hobby.class))).thenAnswer(i -> i.getArgument(0));

        HobbyResponse response = service.create(request);

        assertThat(response.name()).isEqualTo("Violão");
        assertThat(response.frequency()).isEqualTo(Frequency.WEEKLY);
        assertThat(response.descricao()).isEqualTo("Tocar violão");
        verify(repository).save(any(Hobby.class));
    }
}
