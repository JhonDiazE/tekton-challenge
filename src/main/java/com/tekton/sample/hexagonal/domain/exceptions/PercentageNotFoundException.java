package com.tekton.sample.hexagonal.domain.exceptions;


public class PercentageNotFoundException extends RuntimeException {
    public PercentageNotFoundException(String message) {
        super(message);
    }
}
