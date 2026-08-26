package com.example.demoWithRestAPIAndJS;



public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
