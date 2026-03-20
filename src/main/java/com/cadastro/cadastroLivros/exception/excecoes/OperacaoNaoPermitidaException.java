package com.cadastro.cadastroLivros.exception.excecoes;

import org.springframework.http.HttpStatus;


public class OperacaoNaoPermitidaException extends RegraNegocioException  {
    public OperacaoNaoPermitidaException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
