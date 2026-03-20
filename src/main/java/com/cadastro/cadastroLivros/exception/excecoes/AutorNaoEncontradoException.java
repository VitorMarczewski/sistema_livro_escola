package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class AutorNaoEncontradoException extends RegraNegocioException {
    public AutorNaoEncontradoException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
