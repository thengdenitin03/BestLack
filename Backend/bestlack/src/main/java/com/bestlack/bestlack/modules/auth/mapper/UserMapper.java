package com.bestlack.bestlack.modules.auth.mapper;

import com.bestlack.bestlack.modules.auth.dto.response.RegisterResponse;
import com.bestlack.bestlack.modules.auth.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    RegisterResponse toRegisterResponse(User user);
}
