package br.com.julianunes.garage.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CarroNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResponse tratarCarroNaoEncontrado(CarroNaoEncontradoException ex) {
        return new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponse tratarErroDeValidacao(MethodArgumentNotValidException ex) {
        return new ErroResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getBindingResult()
                        .getFieldErrors()
                        .get(0)
                        .getDefaultMessage()
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponse tratarErroDeRegra(IllegalArgumentException ex) {
        return new ErroResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );
    }
}