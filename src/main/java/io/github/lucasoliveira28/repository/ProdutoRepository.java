package io.github.lucasoliveira28.repository;

import io.github.lucasoliveira28.repository.entities.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {
}
