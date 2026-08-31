package br.com.julianunes.garage.exception;

public class CarroNaoEncontradoException extends RuntimeException {

    public CarroNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
