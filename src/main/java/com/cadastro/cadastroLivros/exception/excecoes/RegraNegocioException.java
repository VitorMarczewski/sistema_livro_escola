package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;

public class RegraNegocioException extends RuntimeException{
    public final HttpStatus status;

    public RegraNegocioException(String mensagem, HttpStatus status){
        super(mensagem);
        this.status=status;
    }

    public HttpStatus getStatus(){
        return status;
    }
}
