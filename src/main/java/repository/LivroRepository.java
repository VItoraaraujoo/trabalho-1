package com.example.trabalho.repository;

import com.example.trabalho.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    // Nada precisa ser implementado aqui, o JpaRepository já fornece tudo
}
