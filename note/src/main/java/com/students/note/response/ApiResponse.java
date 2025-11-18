package com.students.note.response;

public class ApiResponse<T> {

    private Status status;
    private T data;
    private ApiError error;

    public ApiResponse() {
    }

    public ApiResponse(Status status, T data, ApiError error) {
        this.status = status;
        this.data = data;
        this.error = error;
    }

    public enum Status {
        SUCCESS, ERROR
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ApiError getError() {
        return error;
    }

    public void setError(ApiError error) {
        this.error = error;
    }

}
