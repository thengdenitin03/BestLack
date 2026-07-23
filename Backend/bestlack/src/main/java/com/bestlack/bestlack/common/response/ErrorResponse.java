package com.bestlack.bestlack.common.response;

import com.bestlack.bestlack.modules.auth.dto.response.FieldErrorResponse;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(

        boolean success,

        String errorCode,

        String message,

        List<FieldErrorResponse> errors,

        Instant timestamp
) {

    public static ErrorResponse of(
            String errorCode,
            String message,
            List<FieldErrorResponse> errors
    ) {
        return new ErrorResponse(
                false,
                errorCode,
                message,
                errors,
                Instant.now()
        );
    }

    public static ErrorResponse of(
            String errorCode,
            String message
    ){
        return new ErrorResponse(
                false,
                errorCode,
                message,
                List.of(),
                Instant.now()
        );
    }
}
