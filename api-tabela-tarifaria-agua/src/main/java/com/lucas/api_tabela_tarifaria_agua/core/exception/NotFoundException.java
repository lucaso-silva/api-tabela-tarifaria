package com.lucas.api_tabela_tarifaria_agua.core.exception;

public class NotFoundException extends SystemBaseException {
    private static final String CODE = "tabela-tarifaria.not-found-exception";
    private static final Integer HTTP_STATUS = 404;

    public NotFoundException(String message)
    {
        super(CODE,message, HTTP_STATUS);
    }
}
