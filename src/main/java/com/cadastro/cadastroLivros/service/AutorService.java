package com.cadastro.cadastroLivros.service;

import com.cadastro.cadastroLivros.data.dto.autor.AutorDTO;
import com.cadastro.cadastroLivros.exception.excecoes.AutorJaCadastradoException;
import com.cadastro.cadastroLivros.exception.excecoes.AutorNaoEncontradoException;
import com.cadastro.cadastroLivros.mapper.AutorDTOMapper;
import com.cadastro.cadastroLivros.model.Autor;
import static com.cadastro.cadastroLivros.mapper.AutorDTOMapper.converterAutorParaDTO;
import com.cadastro.cadastroLivros.repository.AutorRepositorio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepositorio repositorio;

    public AutorService(AutorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Transactional
    public AutorDTO cadastrarAutor(Autor autor) {


        repositorio.findByNomeAndSobrenome(autor.getNome(), autor.getSobrenome())
                .ifPresent(
                        a -> {
                            throw new AutorJaCadastradoException("Autor já cadastrado");
                        }
                );


        Autor autorSalvo = repositorio.save(autor);


        return converterAutorParaDTO(autorSalvo);
    }

    @Transactional
    public AutorDTO removerAutor(long id) {
        Autor autor = repositorio.findById(id).orElseThrow( () -> new AutorNaoEncontradoException("Autor inexistente"));
        repositorio.delete(autor);
        return converterAutorParaDTO(autor);
    }

    @Transactional
    public AutorDTO atualizarAutor(Autor autor) {
        Autor autorSalvo = repositorio.findById(autor.getId()).orElseThrow( () -> new AutorNaoEncontradoException("Autor inexistente"));
        autorSalvo.setNome(autor.getNome());
        autorSalvo.setSobrenome(autor.getSobrenome());


        return converterAutorParaDTO(autorSalvo);
    }

    public List<AutorDTO> buscarListaAutores(){
         return repositorio.findAll().stream().map(AutorDTOMapper::converterAutorParaDTO).toList();

    }

}

