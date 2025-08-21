package com.example.interviewpreparation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * GlobalExceptionHandler handles exceptions for all controllers in the application.
 * '@RestControllerAdvice' combines '@ControllerAdvice' and '@ResponseBody', so all responses are JSON.
 * Each method uses '@ExceptionHandler' to specify which exception it handles.
 */
@RestControllerAdvice // Combines @ControllerAdvice and @ResponseBody
public class GlobalExceptionHandler {
    /**
     * Handles validation errors (e.g., when input is missing or invalid).
     * '@ExceptionHandler' tells Spring to use this method for MethodArgumentNotValidException.
     * Returns an ApiResponse with error details and HTTP 400 status.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldError().getDefaultMessage();
        ApiError error = new ApiError(400, "Validation Error", errorMessage);
        return new ResponseEntity<>(ApiResponse.error(error), HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles resource not found errors (e.g., when a user is not found).
     * '@ExceptionHandler' tells Spring to use this method for ResourceNotFoundException.
     * Returns an ApiResponse with error details and HTTP 404 status.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        ApiError error = new ApiError(404, "Resource Not Found", ex.getMessage());
        return new ResponseEntity<>(ApiResponse.error(error), HttpStatus.NOT_FOUND);
    }

    /**
     * Handles all other exceptions (unexpected errors).
     * '@ExceptionHandler' tells Spring to use this method for any Exception.
     * Returns an ApiResponse with error details and HTTP 500 status.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {
        ApiError error = new ApiError(500, "Internal Server Error", ex.getMessage());
        return new ResponseEntity<>(ApiResponse.error(error), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
