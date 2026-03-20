package com.cadastro.cadastroLivros.repository;

import com.cadastro.cadastroLivros.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNomeAndSobrenome(String nome, String sobrenome);

}
