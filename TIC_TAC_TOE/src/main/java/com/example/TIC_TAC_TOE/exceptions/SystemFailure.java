package com.example.TIC_TAC_TOE.exceptions;

public class SystemFailure extends RuntimeException {
    public SystemFailure(String message) {
        super(message);
    }
}
