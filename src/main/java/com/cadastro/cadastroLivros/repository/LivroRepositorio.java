package com.cadastro.cadastroLivros.repository;

import com.cadastro.cadastroLivros.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LivroRepositorio extends JpaRepository<Livro, Long> , JpaSpecificationExecutor<Livro> {
    boolean existsByIsbn(String isbn);
}
