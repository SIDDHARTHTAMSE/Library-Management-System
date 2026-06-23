package com.library.management.controller;

import com.library.management.dto.request.LoginRequest;
import com.library.management.dto.request.RegisterRequest;
import com.library.management.dto.response.UserResponse;
import com.library.management.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(
        name = "Authentication",
        description = "APIs for user registration and login"
)
public class AuthController {

    private final UserService service;

    @PostMapping("/register")
    @Operation(
            summary = "Register User",
            description = "Creates a new user account"
    )
    public UserResponse register(
            @RequestBody RegisterRequest request) {

        return service.register(request);
    }

    @PostMapping("/login")
    @Operation(
            summary = "Login User",
            description = "Login using email and password"
    )
    public String login(
            @RequestBody LoginRequest request) {

        return service.login(request);
    }
}