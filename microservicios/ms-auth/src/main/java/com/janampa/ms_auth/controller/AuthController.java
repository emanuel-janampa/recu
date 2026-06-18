package com.janampa.ms_auth.controller;

import com.janampa.ms_auth.dto.LoginRequest;
import com.janampa.ms_auth.dto.LoginResponse;
import com.janampa.ms_auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}