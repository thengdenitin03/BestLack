package com.bestlack.bestlack.modules.auth.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record ErrorResponse (

    LocalDateTime timestamp,
    int status,
    boolean success,
    String errorCode,
    String message,
    String path,
    List<FieldErrorResponse> errors

){

}

