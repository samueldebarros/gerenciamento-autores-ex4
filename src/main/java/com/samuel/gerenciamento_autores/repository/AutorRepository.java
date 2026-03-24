package com.samuel.gerenciamento_autores.repository;

import com.samuel.gerenciamento_autores.entity.AutorEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AutorRepository extends JpaRepository<AutorEntity, Long> {
}
