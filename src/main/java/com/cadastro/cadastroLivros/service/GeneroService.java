package com.cadastro.cadastroLivros.service;

import com.cadastro.cadastroLivros.data.dto.genero.GeneroDTO;
import com.cadastro.cadastroLivros.exception.excecoes.GeneroJaCadastradoException;
import com.cadastro.cadastroLivros.exception.excecoes.GeneroNaoEncontradoException;
import com.cadastro.cadastroLivros.mapper.GeneroDTOMapper;
import com.cadastro.cadastroLivros.model.Genero;
import com.cadastro.cadastroLivros.repository.GeneroRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


import static com.cadastro.cadastroLivros.mapper.GeneroDTOMapper.converterGeneroParaDTO;

@Service
public class GeneroService {
    private final GeneroRepositorio repositorio;

    public GeneroService(GeneroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional
    public GeneroDTO cadastrarGenero(Genero genero) {


        repositorio.findByGenero(genero.getGenero())
                .ifPresent(
                        a -> {
                            throw new GeneroJaCadastradoException("Genero já cadastrado");
                        }
                );


        Genero generoSalvo = repositorio.save(genero);


        return converterGeneroParaDTO(genero);
    }

    @Transactional
    public GeneroDTO removerGenero(long id) {
        Genero genero = repositorio.findById(id).orElseThrow( () -> new GeneroNaoEncontradoException("Genero inexistente"));
        repositorio.delete(genero);
        return converterGeneroParaDTO(genero);
    }

    @Transactional
    public GeneroDTO atualizarGenero(Genero genero) {
        Genero generoSalvo = repositorio.findById(genero.getId()).orElseThrow( () -> new GeneroNaoEncontradoException("Genero inexistente"));
        generoSalvo.setGenero(genero.getGenero());


        return converterGeneroParaDTO(genero);
    }

    public List<GeneroDTO> buscarListaGeneros(){
        return repositorio.findAll().stream().map(GeneroDTOMapper::converterGeneroParaDTO).toList();

    }

}
