package com.cadastro.cadastroLivros.exception.handler;

import com.cadastro.cadastroLivros.exception.*;
import com.cadastro.cadastroLivros.exception.excecoes.RegraNegocioException;
import jakarta.validation.constraints.Null;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = { Exception.class })
    public final ResponseEntity<RespostaExcecaoDTO> globalExceptionHandler(Exception ex, WebRequest request) {
        RespostaExcecaoDTO respostaExcecaoDTO = new RespostaExcecaoDTO(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(respostaExcecaoDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

   @ExceptionHandler(value = {RegraNegocioException.class})
    public final ResponseEntity<RespostaExcecaoDTO> regraNegocioExceptionHandler(RegraNegocioException ex, WebRequest request) {
        RespostaExcecaoDTO respostaExcecaoDTO = new RespostaExcecaoDTO(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(respostaExcecaoDTO, ex.getStatus());
   }

   @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    public final ResponseEntity<RespostaExcecaoDTO> erroDeValidacao(MethodArgumentNotValidException ex, WebRequest request) {
        String erros = ex.getBindingResult().getFieldErrors()
                .stream().map(DefaultMessageSourceResolvable::getDefaultMessage).collect(Collectors.joining(" | "));

        RespostaExcecaoDTO respostaExcecaoDTO = new RespostaExcecaoDTO(
                new Date(),
                erros,
                request.getDescription(false)
        );
        return new ResponseEntity<>(respostaExcecaoDTO, HttpStatus.BAD_REQUEST);
   }
   /*
   @ExceptionHandler(value = {DataIntegrityViolationException.class})
    public final ResponseEntity<RespostaExcecaoDTO> erroDeDataIntegrity(DataIntegrityViolationException ex, WebRequest request) {
        String erro = ex.getMessage();

        String mensagem = mapearErrosDataIntegrity(erro);

   }

   public String mapearErrosDataIntegrity(String erro) {
        String resposta =null;



   }

    */
}


