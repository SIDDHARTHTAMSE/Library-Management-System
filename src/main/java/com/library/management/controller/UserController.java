package com.library.management.controller;

import com.library.management.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(
        name = "User Management",
        description = "APIs for managing users"
)
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/count")
    @Operation(summary = "Get Total User Count")
    public long getUserCount() {
        return userRepository.count();
    }
}