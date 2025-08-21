package com.example.interviewpreparation;

// Response object for custom JSON responses
/**
 * HelloResponse is a simple data class (POJO) used to send structured responses.
 * It contains a message and a success flag.
 * 'public' means this class is accessible from anywhere.
 */
public class HelloResponse {
    /**
     * 'private' means only accessible within this class.
     * 'String message' stores the response message.
     * 'boolean success' indicates if the operation was successful.
     */
    private String message;
    private boolean success;

    /**
     * Constructor to initialize HelloResponse with message and success flag.
     * 'public' means accessible from anywhere.
     * '(String message, boolean success)' are parameters to set the fields.
     */
    public HelloResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    /**
     * Getter for 'message'. Returns the message string.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Getter for 'success'. Returns true if successful, false otherwise.
     */
    public boolean isSuccess() {
        return success;
    }
}
