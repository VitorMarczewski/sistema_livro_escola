package com.cadastro.cadastroLivros.mapper;


import com.cadastro.cadastroLivros.data.dto.genero.GeneroDTO;

import com.cadastro.cadastroLivros.model.Genero;

public class GeneroDTOMapper {
    public static GeneroDTO converterGeneroParaDTO(Genero genero) {
        return new GeneroDTO(
                genero.getId(),
                genero.getGenero()
        );
    }
}
