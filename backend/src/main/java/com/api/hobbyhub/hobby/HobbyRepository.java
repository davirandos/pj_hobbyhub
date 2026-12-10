package com.api.hobbyhub.hobby;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Cria o repositório para a entidade Hobby, permitindo operações de CRUD no banco de dados
@Repository
public interface HobbyRepository extends JpaRepository<Hobby, Long> {
}
