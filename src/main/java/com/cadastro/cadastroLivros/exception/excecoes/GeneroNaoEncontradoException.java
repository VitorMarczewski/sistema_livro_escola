package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class GeneroNaoEncontradoException extends RegraNegocioException {
    public GeneroNaoEncontradoException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
