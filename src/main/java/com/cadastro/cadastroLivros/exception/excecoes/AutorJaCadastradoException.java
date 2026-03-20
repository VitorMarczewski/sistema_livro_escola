package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class AutorJaCadastradoException extends RegraNegocioException {
    public AutorJaCadastradoException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
