package com.ngulik.resto_backend.exception.error;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String message) {
        super(message);

    }
}
