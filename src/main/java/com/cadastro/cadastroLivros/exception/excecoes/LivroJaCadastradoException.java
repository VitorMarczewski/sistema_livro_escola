package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class LivroJaCadastradoException extends RegraNegocioException {
    public LivroJaCadastradoException(String message) {
        super(message,HttpStatus.NOT_FOUND);
    }
}
