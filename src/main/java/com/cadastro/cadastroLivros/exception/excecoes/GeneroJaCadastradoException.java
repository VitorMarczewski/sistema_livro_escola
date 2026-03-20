package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class GeneroJaCadastradoException extends RegraNegocioException{
    public GeneroJaCadastradoException(String message) {
        super(message,HttpStatus.CONFLICT);
    }
}
