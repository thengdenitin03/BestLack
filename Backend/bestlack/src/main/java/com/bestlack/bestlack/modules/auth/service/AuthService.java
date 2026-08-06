package com.bestlack.bestlack.modules.auth.service;

import com.bestlack.bestlack.modules.auth.dto.request.RegisterRequest;
import com.bestlack.bestlack.modules.auth.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);
}
