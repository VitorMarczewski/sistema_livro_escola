package com.cadastro.cadastroLivros.mapper;

import com.cadastro.cadastroLivros.data.dto.autor.AutorDTO;
import com.cadastro.cadastroLivros.model.Autor;

public class AutorDTOMapper {
    public static AutorDTO converterAutorParaDTO(Autor autor) {
        return new AutorDTO(
                autor.getId(),
                autor.getNome(),
                autor.getSobrenome()
        );
    }
}
