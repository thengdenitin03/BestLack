package com.bestlack.bestlack.modules.auth.controller;

import com.bestlack.bestlack.modules.auth.dto.request.RegisterRequest;
import com.bestlack.bestlack.modules.auth.dto.response.ApiResponse;
import com.bestlack.bestlack.modules.auth.dto.response.RegisterResponse;
import com.bestlack.bestlack.modules.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    public ResponseEntity<ApiResponse<RegisterResponse>> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        RegisterResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "User registered successfully.",
                                response
                        )
                );
    }

}