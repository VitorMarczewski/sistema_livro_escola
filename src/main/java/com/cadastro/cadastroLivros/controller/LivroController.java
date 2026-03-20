package com.cadastro.cadastroLivros.controller;

import com.cadastro.cadastroLivros.data.dto.livro.LivroAtualizarDTO;
import com.cadastro.cadastroLivros.data.dto.livro.LivroCriacaoDTO;
import com.cadastro.cadastroLivros.data.dto.livro.LivroRespostaDTO;
import com.cadastro.cadastroLivros.data.dto.pagina.PaginaDTO;
import com.cadastro.cadastroLivros.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {


    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public LivroRespostaDTO buscarPorId(@PathVariable Long id){
        return service.buscarLivroPorId(id);
    }

    @GetMapping("")
    public PaginaDTO buscarTodosLivros(
            Pageable pageable,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) Boolean estaDisponivel

    ){
        return service.buscarTodosLivros(pageable,titulo,autor,genero,estaDisponivel);
    }

    @PostMapping("")
    public LivroRespostaDTO cadastrarLivro(@RequestBody @Valid LivroCriacaoDTO livro){
        return service.cadastrarLivro(livro);
    }

    @PutMapping("/{id}")
    public LivroRespostaDTO atualizarLivro(@PathVariable Long id ,
                                           @RequestBody @Valid LivroAtualizarDTO livro){
        return service.atualizarLivro(id,livro);
    }

    @PostMapping("/{id}/emprestar")
    public ResponseEntity<Void> emprestarLivro(@PathVariable Long id){
        service.emprestarLivro(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/devolver")
    public ResponseEntity<Void> devolverLivro(@PathVariable Long id){
        service.devolverLivro(id);
        return ResponseEntity.noContent().build();
    }
}
