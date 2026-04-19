package com.library.controller;

import com.library.dto.CreateUserRequest;
import com.library.dto.SignupResponse;
import com.library.dto.UserResponse;
import com.library.entity.User;
import com.library.entity.Role;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    // 👨‍💼 Add Librarian
    @PostMapping("/add-librarian")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SignupResponse> addLibrarian(@RequestBody CreateUserRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(Role.LIBRARIAN);

        SignupResponse response = userService.registerUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // View All Users (ADMIN only)
    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}