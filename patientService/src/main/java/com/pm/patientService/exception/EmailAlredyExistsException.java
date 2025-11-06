package com.pm.patientService.exception;

public class EmailAlredyExistsException extends RuntimeException {
    public EmailAlredyExistsException(String message) {
        super(message);
    }
}
