package com.cadastro.cadastroLivros.exception;

import java.util.Date;

public record RespostaExcecaoDTO(Date timestamp, String mensagem, String descricao ) {
}
