package com.wxrley.conversionapi.exception;

/**
 * Exceção lançada quando unidade de conversão não é suportada.
 * Usada por ConversionValidator para unidades não suportadas.
 */
public class UnsupportedUnitException extends RuntimeException {

    public UnsupportedUnitException(String message) {
        super(message);
    }
}
