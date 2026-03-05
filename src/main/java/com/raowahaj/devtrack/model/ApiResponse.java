package com.raowahaj.devtrack.model;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;           // T = whatever type of data you want to return

    // Constructor for success responses
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // Getters — needed for Jackson to serialize this to JSON
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData()         { return data; }
}
