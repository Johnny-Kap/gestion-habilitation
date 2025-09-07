package com.example.gestion_habilitation.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ConflictException extends BaseException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String message, Throwable cause) {
        super(message, cause);
    }

    public ConflictException(String code, String message, Object... args) {
        super(code, message, args);
    }

    public ConflictException(String code, String message, Throwable cause, Object... args) {
        super(code, message, cause, args);
    }
}
