package com.cadastro.cadastroLivros.controller;

import com.cadastro.cadastroLivros.data.dto.autor.AutorDTO;
import com.cadastro.cadastroLivros.model.Autor;
import com.cadastro.cadastroLivros.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autor")
public class AutorController {
    private final AutorService service;

    public AutorController(AutorService autorService){
        this.service = autorService;
    }

    @GetMapping("")
    public List<AutorDTO> listarAutores(){

        return service.buscarListaAutores();
    }

    @PostMapping("")
    public AutorDTO cadastrarAutor(@RequestBody @Valid Autor autor){

        return service.cadastrarAutor(autor);
    }

    @DeleteMapping("{id}")
    public AutorDTO removerAutor(@PathVariable long id){
        return service.removerAutor(id);
    }

    @PutMapping("")
    public AutorDTO atualizarAutor(@RequestBody  @Valid Autor autor){
        return service.atualizarAutor(autor);
    }
}
