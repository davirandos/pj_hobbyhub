package com.api.hobbyhub.hobby;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/hobbies")
public class HobbyController {
    private final HobbyService service;

    public HobbyController(HobbyService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<HobbyResponse> create(@Valid @RequestBody CreateHobbyRequest request) {
        HobbyResponse response = service.create(request);
         return ResponseEntity
            .created(URI.create("/api/hobbies/" + response.id()))
            .body(response);
    }
}
