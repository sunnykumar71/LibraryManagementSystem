package com.library.service;

import com.library.dto.AuthenticationRequest;
import com.library.dto.AuthenticationResponse;
import com.library.dto.SignupResponse;
import com.library.dto.UserResponse;
import com.library.entity.User;

import java.util.List;

public interface UserService {

    // 👤 Create (Signup)
    SignupResponse registerUser(User user);

    // Create (Login)
    AuthenticationResponse login(AuthenticationRequest request);

    UserResponse findById(Long id);

    User findByUsername(String username);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, User user);

    void deleteUser(Long id);
}