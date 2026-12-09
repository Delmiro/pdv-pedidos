package com.pdv.pedidos.exception;

import com.pdv.pedidos.dto.response.ErroResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponse handleValidaton(MethodArgumentNotValidException ex) {
        return new ErroResponse(primeiraMensagem(ex));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponse handleUnreadable(HttpMessageNotReadableException ex) {
        return new ErroResponse("Dado invalidos");
    }

    private String primeiraMensagem(MethodArgumentNotValidException ex) {
        if (ex.getBindingResult().getFieldErrors().isEmpty()) {
            return "Dados invalidos";
        }
        return ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
    }
}