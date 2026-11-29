package com.Emanuel.GerenciadorDePedidos.Infra.Exceptions;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.AuthenticationException;
import java.nio.file.AccessDeniedException;

@RestControllerAdvice //Indica que é uma classe específica para tratar erros
public class TratadorDeErros {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity trata404(){
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity trata400(MethodArgumentNotValidException ex){
        var erros = ex.getFieldErrors();

        var errosFormatados = erros.stream()
                .map(DadosErroValidacao::new)
                .toList();


        return ResponseEntity.badRequest().body(errosFormatados);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity tratarErroDeCredenciais(BadCredentialsException ex){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity tratarErroDeAutenticacao(AuthenticationException ex){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Falha ao autenticar");
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity tratarErroDeAcesso(AccessDeniedException ex){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Acesso negado");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity tratarErroDeServidor(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro: " + ex.getMessage());
    }

    public record DadosErroValidacao(String campo, String mensagem){
        public DadosErroValidacao(FieldError err){
            this(err.getField(), err.getDefaultMessage());
        }
    }

}

