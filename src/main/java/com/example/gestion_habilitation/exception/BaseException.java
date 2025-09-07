package com.example.gestion_habilitation.exception;
import lombok.Getter;

@Getter
public abstract class BaseException extends RuntimeException {

    private final String code;
    private final Object[] args;

    public BaseException(String message) {
        super(message);
        this.code = null;
        this.args = null;
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
        this.code = null;
        this.args = null;
    }

    public BaseException(String code, String message, Object... args) {
        super(message);
        this.code = code;
        this.args = args;
    }

    public BaseException(String code, String message, Throwable cause, Object... args) {
        super(message, cause);
        this.code = code;
        this.args = args;
    }
}
