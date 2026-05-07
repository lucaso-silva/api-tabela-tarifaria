package com.lucas.api_tabela_tarifaria_agua.core.exception;

public class DomainException extends SystemBaseException {
    private static final String CODE = "tabela-tarifaria.domain-exception";
    private static final Integer HTTP_STATUS = 400;

    public DomainException(String message) {
        super(CODE,message,HTTP_STATUS);
    }
}
