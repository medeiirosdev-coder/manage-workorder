package com.medeiros.os.exceptions;

public class CriticalWOAlreadyExists extends RuntimeException {
    public CriticalWOAlreadyExists(String message) {
        super(message);
    }
}
