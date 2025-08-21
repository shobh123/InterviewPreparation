package com.example.interviewpreparation;

// Standard API response wrapper for success and error
/**
 * ApiResponse is a generic wrapper for all API responses.
 * It uses generics ('<T>') to allow any type of data to be returned.
 * 'public' means this class is accessible from anywhere.
 */
public class ApiResponse<T> {
    /**
     * 'private' means only accessible within this class.
     * 'boolean success' indicates if the operation was successful.
     * 'T data' holds the actual response data (can be any type).
     * 'ApiError error' holds error details if the response is unsuccessful.
     */
    private boolean success;
    private T data;
    private ApiError error;

    /**
     * Constructor to initialize ApiResponse with success, data, and error.
     */
    public ApiResponse(boolean success, T data, ApiError error) {
        this.success = success;
        this.data = data;
        this.error = error;
    }

    /**
     * Getter for 'success'. Returns true if successful, false otherwise.
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Getter for 'data'. Returns the response data.
     */
    public T getData() {
        return data;
    }

    /**
     * Getter for 'error'. Returns error details if present.
     */
    public ApiError getError() {
        return error;
    }

    /**
     * Static factory method to create a successful response.
     * 'ok' means success, takes data as parameter.
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, null);
    }

    /**
     * Static factory method to create an error response.
     * 'error' means failure, takes ApiError as parameter.
     */
    public static <T> ApiResponse<T> error(ApiError error) {
        return new ApiResponse<>(false, null, error);
    }
}

/**
 * ApiError holds error details for failed responses.
 * 'public' means accessible from anywhere.
 */
class ApiError {
    private int code; // Error code (e.g., 400, 404, 500)
    private String message; // Short error message
    private String details; // Detailed error description

    /**
     * Constructor to initialize ApiError with code, message, and details.
     */
    public ApiError(int code, String message, String details) {
        this.code = code;
        this.message = message;
        this.details = details;
    }

    /**
     * Getter for 'code'. Returns the error code.
     */
    public int getCode() {
        return code;
    }

    /**
     * Getter for 'message'. Returns the error message.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Getter for 'details'. Returns detailed error description.
     */
    public String getDetails() {
        return details;
    }
}
