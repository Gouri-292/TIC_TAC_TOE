package com.example.TIC_TAC_TOE.exceptions;

public class ResourceUnavailable extends RuntimeException {
    public ResourceUnavailable(String message) {
        super(message);
    }
}
