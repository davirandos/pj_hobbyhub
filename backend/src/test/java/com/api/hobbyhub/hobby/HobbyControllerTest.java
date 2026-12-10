package com.api.hobbyhub.hobby;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HobbyController.class)
class HobbyControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    HobbyService service;

    @Test
    void deveRetornar201AoCriarHobby() throws Exception {
        when(service.create(any(CreateHobbyRequest.class)))
        .thenReturn(new HobbyResponse(1L, "Violão", Frequency.WEEKLY, "Tocar violão"));

        mockMvc.perform(post("/api/hobbies")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Violão","frequency":"WEEKLY","descricao":"Tocar violão"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/hobbies/1"))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Violão"));
    }

    @Test
    void deveRetornar400QuandoNomeEstiverEmBranco() throws Exception {
        when(service.create(any(CreateHobbyRequest.class)))
        .thenReturn(new HobbyResponse(1L, "x", Frequency.WEEKLY, "x"));

        mockMvc.perform(post("/api/hobbies")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {"name":"","frequency":"WEEKLY","descricao":"x"}
                """))
            .andExpect(status().isBadRequest());
            verify(service, never()).create(any());
    }
}
