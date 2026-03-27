package com.gerenciamentocategorias.repository;

import com.gerenciamentocategorias.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}