package com.bestlack.bestlack.modules.auth.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T> (

    LocalDateTime timestamp,
    int status,
    boolean success,
    String message,
    T data
){
    public static <T> ApiResponse <T> success(String message, T data){
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .success(true)
                .message(message)
                .data(data)
                .build();
    }
    public static <T> ApiResponse<T> success(T data){
        return success("Request processed successfully", data);
    }

    public static ApiResponse<Void> success(String message){
        return success(message, null);
    }
}