package com.cadastro.cadastroLivros.service;

import com.cadastro.cadastroLivros.data.dto.livro.LivroAtualizarDTO;
import com.cadastro.cadastroLivros.data.dto.livro.LivroCriacaoDTO;
import com.cadastro.cadastroLivros.data.dto.livro.LivroRespostaDTO;
import com.cadastro.cadastroLivros.data.dto.pagina.PaginaDTO;
import com.cadastro.cadastroLivros.exception.excecoes.AutorNaoEncontradoException;
import com.cadastro.cadastroLivros.exception.excecoes.GeneroNaoEncontradoException;
import com.cadastro.cadastroLivros.exception.excecoes.LivroNaoEncontradoException;
import com.cadastro.cadastroLivros.exception.excecoes.RegraNegocioException;
import com.cadastro.cadastroLivros.mapper.LivroDTOMapper;
import com.cadastro.cadastroLivros.model.Autor;
import com.cadastro.cadastroLivros.model.Genero;
import com.cadastro.cadastroLivros.model.Livro;
import com.cadastro.cadastroLivros.repository.AutorRepositorio;
import com.cadastro.cadastroLivros.repository.GeneroRepositorio;
import com.cadastro.cadastroLivros.repository.LivroRepositorio;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.cadastro.cadastroLivros.mapper.LivroDTOMapper.*;
import static com.cadastro.cadastroLivros.specification.LivroSpecs.*;


@Service
public class LivroService {

    private final LivroRepositorio livroRepositorio;
    private final GeneroRepositorio generoRepositorio;
    private final AutorRepositorio autorRepositorio;

    public LivroService(LivroRepositorio livroRepositorio, GeneroRepositorio generoRepositorio, AutorRepositorio autorRepositorio) {
        this.livroRepositorio = livroRepositorio;
        this.generoRepositorio= generoRepositorio;
        this.autorRepositorio = autorRepositorio;
    }

    public LivroRespostaDTO buscarLivroPorId(Long id){
        return converterParaRespostaDTO(livroRepositorio.findById(id).orElseThrow(
                ()-> new LivroNaoEncontradoException("Nenhum livro encontrado com o id: "+id)
        ));
    }

    public PaginaDTO buscarTodosLivros(Pageable pageable, String titulo, String autor, String genero, Boolean estaDisponivel){
        Specification<Livro> filtrosPesquisa =
                temTitulo(titulo)
                        .and(temAutor(autor))
                        .and(temGenero(genero))
                        .and(estaDisponivel(estaDisponivel));

        Page<Livro> paginaLivros = livroRepositorio.findAll(filtrosPesquisa,pageable);

        List<LivroRespostaDTO> livrosDTO = paginaLivros.map(LivroDTOMapper::converterParaRespostaDTO).getContent();

        return new PaginaDTO(
                livrosDTO,
                paginaLivros.getNumber(),
                paginaLivros.getTotalPages(),
                paginaLivros.getTotalElements(),
                paginaLivros.isLast()
        );
    }

    @Transactional
    public LivroRespostaDTO cadastrarLivro(LivroCriacaoDTO livroDTO){
        if(livroRepositorio.existsByIsbn(livroDTO.isbn())){
            throw new RegraNegocioException("O isbn já está cadastrado", HttpStatus.CONFLICT);
        }
        Genero genero = generoRepositorio.findById(livroDTO.generoId()).orElseThrow( () -> new GeneroNaoEncontradoException("Genero não encontrado"));
        Autor autor = autorRepositorio.findById(livroDTO.autorId()).orElseThrow(()-> new AutorNaoEncontradoException("Autor não cadastrado"));


        Livro livro = converterCriacaoDTOParaEntity(livroDTO, genero, autor);

        Livro livroSalvo = livroRepositorio.save(livro);

        return converterParaRespostaDTO(livroSalvo);

    }

    @Transactional
    public LivroRespostaDTO atualizarLivro(Long id , LivroAtualizarDTO livroAtualizarDTO){
        Livro livroSalvo = livroRepositorio.findById(id).orElseThrow(
                ()-> new LivroNaoEncontradoException("Nenhum livro encontrado com o id: "+id)
        );

        livroSalvo.setDataLancamento(livroAtualizarDTO.dataLancamento());
        livroSalvo.setTitulo(livroAtualizarDTO.titulo());

        livroRepositorio.save(livroSalvo);

        return converterParaRespostaDTO(livroSalvo);

    }

    @Transactional
    public void emprestarLivro(Long id){
        Livro livroSalvo = livroRepositorio.findById(id).orElseThrow(()-> new LivroNaoEncontradoException("Nenhum livro encontrado com esse id"));


        //verifica se esta disponivel para emprestimo
        if(livroSalvo.getQuantidadeDisponivel() <= 0) {
            throw new RegraNegocioException("Livro indisponivel para emprestivo", HttpStatus.CONFLICT);
        }

        //diminui a quantidade disponivel
        livroSalvo.setQuantidadeDisponivel(livroSalvo.getQuantidadeDisponivel() - 1);

        //se tiver 0 disponivel o campo ativo fica falso
        if(livroSalvo.getQuantidadeDisponivel() <= 0){
            livroSalvo.setAtivo(false);
        }


    }

    @Transactional
    public void devolverLivro(Long id){
        Livro livroSalvo = livroRepositorio.findById(id).orElseThrow(()-> new LivroNaoEncontradoException("Nenhum livro encontrado com esse id"));

        if(livroSalvo.getQuantidadeDisponivel() >= livroSalvo.getQuantidadeTotal()){
            throw new RegraNegocioException("Todos os livros já foram devolvidos", HttpStatus.CONFLICT);
        }

        livroSalvo.setQuantidadeDisponivel(livroSalvo.getQuantidadeDisponivel() + 1);
        livroSalvo.setAtivo(true);





    }
}
