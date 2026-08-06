package com.bestlack.bestlack.modules.auth.service;

import com.bestlack.bestlack.common.enums.ErrorCode;
import com.bestlack.bestlack.common.exception.BusinessException;
import com.bestlack.bestlack.modules.auth.dto.request.RegisterRequest;
import com.bestlack.bestlack.modules.auth.dto.response.RegisterResponse;
import com.bestlack.bestlack.modules.auth.entity.User;
import com.bestlack.bestlack.modules.auth.mapper.UserMapper;
import com.bestlack.bestlack.modules.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public RegisterResponse register(RegisterRequest request){
        validateEmailAvailability(request.email());

        User user = buildUser(request);

        User savedUser = saveUser(user);

        return userMapper.toRegisterResponse(savedUser);

    }
    private void validateEmailAvailability(String email) {

        if (userRepository.existsByEmail(email)) {
            throw new BusinessException(ErrorCode.USER_ALREADY_EXISTS);
        }
    }

    private User buildUser(RegisterRequest request) {

        User user = new User();

        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        user.setEmailVerified(false);
        user.setActive(true);

        return user;
    }

    private User saveUser(User user) {
        return userRepository.save(user);
    }
}

