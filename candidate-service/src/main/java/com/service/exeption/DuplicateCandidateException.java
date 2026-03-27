package com.service.exeption;

public class DuplicateCandidateException extends RuntimeException {

    public DuplicateCandidateException(String message) {
        super(message);
    }
}