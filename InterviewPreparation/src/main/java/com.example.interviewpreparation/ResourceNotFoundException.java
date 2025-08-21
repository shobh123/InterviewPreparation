package com.example.interviewpreparation;

// Custom exception for resource not found errors
/**
 * ResourceNotFoundException is a custom exception for resource not found errors.
 * 'public' means this class is accessible from anywhere.
 * It extends RuntimeException, so it is an unchecked exception (does not need to be declared or caught).
 * Used in controllers to signal that a requested resource was not found.
 */
public class ResourceNotFoundException extends RuntimeException {
    /**
     * Constructor to create the exception with a custom error message.
     * 'public' means accessible from anywhere.
     * 'String message' is the error message.
     */
    public ResourceNotFoundException(String message) {
        super(message); // Calls the parent class (RuntimeException) constructor
    }
}
