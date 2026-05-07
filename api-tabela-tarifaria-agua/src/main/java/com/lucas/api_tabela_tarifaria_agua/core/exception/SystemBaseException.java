package com.lucas.api_tabela_tarifaria_agua.core.exception;

import lombok.Getter;

@Getter
public class SystemBaseException extends RuntimeException {
    private final String code;
    private final Integer httpStatus;

    public SystemBaseException(String code, String message, Integer httpStatus) {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }
}
