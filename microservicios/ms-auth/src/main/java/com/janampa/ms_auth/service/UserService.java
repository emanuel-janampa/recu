package com.janampa.ms_auth.service;

import com.janampa.ms_auth.dto.LoginRequest;
import com.janampa.ms_auth.dto.LoginResponse;
import com.janampa.ms_auth.dto.UserRequest;
import com.janampa.ms_auth.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse create(UserRequest request);

    List<UserResponse> getAll();

    UserResponse getById(Long id);

    UserResponse update(Long id, UserRequest request);

    void delete(Long id);

    LoginResponse login(LoginRequest request);
}