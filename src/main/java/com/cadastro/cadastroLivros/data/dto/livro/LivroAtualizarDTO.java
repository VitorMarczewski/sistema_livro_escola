package com.cadastro.cadastroLivros.data.dto.livro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
public record LivroAtualizarDTO(

        @NotBlank(message = "O titulo é obrigatório")
        String titulo,
        @NotBlank(message = "O isbn é obrigatório")
        String isbn,


        @NotNull(message = "A data de lançamento é obrigatório")
        LocalDate dataLancamento,

        @NotNull(message = "O id do autor é obrigatório")
        long autorId,

        @NotNull(message = "O id do genero é obrigatório")
        long generoId
) {
}
