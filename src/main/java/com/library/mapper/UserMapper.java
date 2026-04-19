package com.library.mapper;

import com.library.dto.SignupResponse;
import com.library.entity.User;

public class UserMapper {

    public static SignupResponse toSignupResponse(User user) {
        return new SignupResponse(
                "User registered successfully",
                user.getUsername(),
                user.getRole().name()
        );
    }
}