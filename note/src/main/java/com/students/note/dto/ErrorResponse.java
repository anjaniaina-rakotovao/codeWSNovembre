package com.students.note.dto;

public class ErrorResponse {
    private String message;
    private String code;

    public ErrorResponse() {}

    public ErrorResponse(String message, String code) {
        this.message = message;
        this.code = code;
    }

    // Getters et Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}