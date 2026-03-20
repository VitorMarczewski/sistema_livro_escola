package com.cadastro.cadastroLivros.controller;

import com.cadastro.cadastroLivros.data.dto.genero.GeneroDTO;
import com.cadastro.cadastroLivros.model.Genero;
import com.cadastro.cadastroLivros.service.GeneroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genero")
public class GeneroController {
    private final GeneroService service;

    public GeneroController(GeneroService service){
        this.service = service;
    }

    @GetMapping("")
    public List<GeneroDTO> listarGeneros(){
        return service.buscarListaGeneros();
    }

    @PostMapping("")
    public GeneroDTO cadastrarGenero(@RequestBody @Valid Genero genero){

        return service.cadastrarGenero(genero);
    }

    @DeleteMapping("{id}")
    public GeneroDTO removerGenero(@PathVariable long id){
        return service.removerGenero(id);
    }

    @PutMapping("")
    public GeneroDTO atualizarGenero(@RequestBody @Valid Genero genero){
        return service.atualizarGenero(genero);
    }
}
