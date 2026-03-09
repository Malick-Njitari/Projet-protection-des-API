package com.example.demo.exception;

public class LivreNotFoundException extends RuntimeException {
    public LivreNotFoundException(String msg) {
        super(msg);
    }
}
