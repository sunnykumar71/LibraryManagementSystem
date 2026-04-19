package com.library.service.impl;

import com.library.dto.AuthenticationRequest;
import com.library.dto.AuthenticationResponse;
import com.library.dto.SignupResponse;
import com.library.dto.UserResponse;
import com.library.entity.Role;
import com.library.entity.User;
import com.library.mapper.UserMapper;
import com.library.repository.UserRepository;
import com.library.security.JwtService;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    // 👤 Register User
    @Override
    public SignupResponse registerUser(User user) {

        validateUser(user);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        User savedUser=userRepository.save(user);
        return UserMapper.toSignupResponse(savedUser);
    }

    // Login
    @Override
    public AuthenticationResponse login(AuthenticationRequest request){

        // 🔐 Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );


        // 👤 Get authenticated user
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        // 🎟️ Generate JWT
        String token = jwtService.generateToken(userDetails);

        return new AuthenticationResponse(token);
    }


    // *****************************************************************************************************************//
    @Override
    public UserResponse findById(Long id) {

        User existing=userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User Not FOund with id: "+id));

        return new UserResponse(
                existing.getId(),
                existing.getUsername(),
                existing.getRole().name()
        );
    }

    // 🔍 Find user by username
    @Override
    public User findByUsername(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));

    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll().stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getRole().name()
                ))
                .toList();
    }

    @Override
    public UserResponse updateUser(Long id, User user) {

        User existing=userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User Not Found"));

        existing.setUsername(user.getUsername());
        existing.setRole(user.getRole());

        userRepository.save(existing);

        return new UserResponse(
                existing.getId(),
                existing.getUsername(),
                existing.getRole().name()
        );
    }

    @Override
    public void deleteUser(Long id) {

        User existing=userRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("User Not Found with id: "+id+" So we can't delete"));
        userRepository.delete(existing);
    }

    // 🔥 Validation Logic (Improved)
    private void validateUser(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }

        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }

        // 🔍 Duplicate check
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
    }
}