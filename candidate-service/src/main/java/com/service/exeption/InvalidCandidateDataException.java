package com.service.exeption;

public class InvalidCandidateDataException extends RuntimeException {

    public InvalidCandidateDataException(String message) {
        super(message);
    }

    public InvalidCandidateDataException(String message, Throwable cause) {
        super(message, cause);
    }
}