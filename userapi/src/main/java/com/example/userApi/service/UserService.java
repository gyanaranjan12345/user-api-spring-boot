package com.example.userApi.service;

import com.example.userApi.dto.UserRequest;
import com.example.userApi.dto.UserResponse;

import com.example.userApi.dto.UserRequest;
import com.example.userApi.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(
            UserRequest request);

    UserResponse getUserById(
            Long id);

    List<UserResponse> getAllUsers();
}