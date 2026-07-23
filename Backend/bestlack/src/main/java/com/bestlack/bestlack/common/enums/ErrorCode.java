package com.bestlack.bestlack.common.enums;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong"),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Validation failed"),

    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "Invalid Credentials"),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "Invalid Token"),
    TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "Token expired"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "Access denied"),

    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "User not found"),
    USER_ALREADY_EXISTS(HttpStatus.CONFLICT, "User already exists"),

    ORGANIZATION_NOT_FOUND(HttpStatus.NOT_FOUND, "Organization not found"),

    WORKSPACE_NOT_FOUND(HttpStatus.NOT_FOUND, "Workspace not found"),

    CHANNEL_NOT_FOUND(HttpStatus.NOT_FOUND, "Channel not found"),

    MESSAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "Message not found");

    private final HttpStatus status;
    private final String message;

    ErrorCode(HttpStatus status, String message){
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
