package com.students.note.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseWrapper<T> {
    private String status;
    private T data;
    private ErrorResponse error;
    private Meta meta;

    // Constructeurs
    public ResponseWrapper() {
    }

    public ResponseWrapper(String status, T data, ErrorResponse error, Meta meta) {
        this.status = status;
        this.data = data;
        this.error = error;
        this.meta = meta;
    }

    // Méthodes statiques pour faciliter la création
    public static <T> ResponseWrapper<T> success(T data) {
        return new ResponseWrapper<>("success", data, null, new Meta(LocalDateTime.now()));
    }

    public static <T> ResponseWrapper<T> success(T data, Meta meta) {
        return new ResponseWrapper<>("success", data, null, meta);
    }

    public static <T> ResponseWrapper<T> error(String message, String code) {
        return new ResponseWrapper<>("error", null, new ErrorResponse(message, code), new Meta(LocalDateTime.now()));
    }

    // Getters et Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ErrorResponse getError() {
        return error;
    }

    public void setError(ErrorResponse error) {
        this.error = error;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }
}