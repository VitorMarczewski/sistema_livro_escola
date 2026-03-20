package com.cadastro.cadastroLivros.mapper;

import com.cadastro.cadastroLivros.data.dto.livro.LivroCriacaoDTO;
import com.cadastro.cadastroLivros.data.dto.livro.LivroRespostaDTO;
import com.cadastro.cadastroLivros.model.Autor;
import com.cadastro.cadastroLivros.model.Genero;
import com.cadastro.cadastroLivros.model.Livro;

import java.util.ArrayList;
import java.util.List;

public class LivroDTOMapper {

    public static LivroRespostaDTO converterParaRespostaDTO(Livro livro) {

        return new LivroRespostaDTO(
                livro.getId(),
                livro.getTitulo(),            // 2º (Titulo)
                livro.getIsbn(),              // 3º (ISBN)
                livro.getQuantidadeTotal(),    // 4º (Total - Integer)
                livro.getQuantidadeDisponivel(),// 5º (Disp - Integer)
                livro.isAtivo(),
                livro.getDataLancamento(),

                livro.getAutor().getId(),
                livro.getGenero().getId()
        );
    }

    public static List<LivroRespostaDTO> mapearParaListaRespostaDTO(List<Livro> livros) {
        List<LivroRespostaDTO> livrosDTO = new ArrayList<LivroRespostaDTO>();

        for(Livro livro : livros){
            livrosDTO.add(LivroDTOMapper.converterParaRespostaDTO(livro));
        }

        return livrosDTO;
    }

    public static Livro converterCriacaoDTOParaEntity(LivroCriacaoDTO livroDTO, Genero genero, Autor autor) {
        Livro livro = new Livro();
        livro.setTitulo(livroDTO.titulo());
        livro.setIsbn(livroDTO.isbn());
        livro.setDataLancamento(livroDTO.dataLancamento());
        livro.setQuantidadeTotal(livroDTO.quantidadeTotal());
        livro.setQuantidadeDisponivel(livroDTO.quantidadeTotal());
        livro.setAtivo(true);
        livro.setAutor(autor);
        livro.setGenero(genero);

        return livro;
    }


}



