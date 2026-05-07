package com.lucas.api_tabela_tarifaria_agua.core.exception;

public class InvalidDataException extends SystemBaseException {
    private static final String CODE = "tabela-tarifaria.invalid-data";
    private static final Integer HTTP_STATUS = 400;

    public InvalidDataException(String message) {
        super(CODE, message, HTTP_STATUS);
    }
}
