package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class LivroNaoEncontradoException extends RegraNegocioException {
    public LivroNaoEncontradoException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
