package com.exceptions;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String message) {

        super(message);
    }
}