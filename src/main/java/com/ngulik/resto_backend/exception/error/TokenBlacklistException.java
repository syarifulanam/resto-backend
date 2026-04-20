package com.ngulik.resto_backend.exception.error;

public class TokenBlacklistException extends RuntimeException {

    public TokenBlacklistException(String message) {
        super(message);
    }
}
