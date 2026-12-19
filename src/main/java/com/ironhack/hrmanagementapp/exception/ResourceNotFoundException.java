package com.ironhack.hrmanagementapp.exception;

/**
 * Thrown when a requested record (employee, training, ...) does not exist.
 * The GlobalExceptionHandler turns it into an HTTP 404 response.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, Long id) {
        super(resource + " not found with id: " + id);
    }
}
