package com.api.hobbyhub.hobby;

import org.springframework.stereotype.Service;

// Cria o serviço para a entidade Hobby, responsável por implementar a lógica de negócio e interagir com o repositório
@Service
public class HobbyService {
    private final HobbyRepository hobbyRepository;

    // Construtor para injetar o repositório de Hobby
    public HobbyService(HobbyRepository hobbyRepository) {
        this.hobbyRepository = hobbyRepository;
    }

    // Método para criar um novo hobby a partir de uma requisição de criação
    public HobbyResponse create(CreateHobbyRequest request) {
        Hobby hobby = new Hobby(request.name(), request.frequency(), request.descricao());
        Hobby saved = hobbyRepository.save(hobby);
        return new HobbyResponse(saved.getId(), saved.getName(), saved.getFrequency(), saved.getDescricao());
    }
}
