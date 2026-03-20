package com.cadastro.cadastroLivros.data.dto.livro;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LivroRespostaDTO(
        Long id,
        String titulo,
        String isbn,
        Integer quantidadeTotal,
        Integer quantidadeDisponivel,
        boolean estaDisponivel,
        LocalDate dataLancamento,
        long autorId,
        long generoId
) {}
