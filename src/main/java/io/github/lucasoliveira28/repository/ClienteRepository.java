package io.github.lucasoliveira28.repository;

import io.github.lucasoliveira28.repository.entities.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
}
