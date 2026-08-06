package com.romain.demo.exception;

public class InternalServerException extends RuntimeException {
    public InternalServerException(String message) {
        super(message);
    }
    public InternalServerException(String message, Throwable cause) {
        super(message, cause);
    }
}
