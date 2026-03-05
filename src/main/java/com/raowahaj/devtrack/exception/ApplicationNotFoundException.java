package com.raowahaj.devtrack.exception;

public class ApplicationNotFoundException extends RuntimeException {

    public ApplicationNotFoundException(Long id) {
        super("Job application with ID " + id + " not found");
    }
}