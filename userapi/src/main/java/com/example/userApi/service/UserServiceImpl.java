package com.example.userApi.service;

import com.example.userApi.dto.UserRequest;
import com.example.userApi.dto.UserResponse;
import com.example.userApi.entity.User;
import com.example.userApi.exception.UserAlreadyExistsException;
import com.example.userApi.exception.UserNotFoundException;
import com.example.userApi.mapper.UserMapper;
import com.example.userApi.repository.UserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl
        implements UserService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    UserServiceImpl.class
            );

    private final UserRepository userRepository;


    public UserServiceImpl(
            UserRepository userRepository) {

        this.userRepository = userRepository;
    }


    // =========================
    // POST
    // =========================

    @Override
    @Transactional
    public UserResponse createUser(
            UserRequest request) {

        log.info(
                "Creating user with email: {}",
                request.getEmail()
        );

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new UserAlreadyExistsException(
                    "User already exists with email: "
                            + request.getEmail()
            );
        }

        User user =
                UserMapper.toEntity(request);

        User savedUser =
                userRepository.save(user);

        log.info(
                "User created successfully with id: {}",
                savedUser.getId()
        );

        return UserMapper.toResponse(
                savedUser
        );
    }


    // =========================
    // GET BY ID
    // =========================

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(
            Long id) {

        log.info(
                "Fetching user with id: {}",
                id
        );

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new UserNotFoundException(
                                        "User not found with id: "
                                                + id
                                )
                        );

        return UserMapper.toResponse(user);
    }


    // =========================
    // GET ALL
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        log.info("Fetching all users");

        List<User> users =
                userRepository.findAll();

        return users.stream()
                .map(UserMapper::toResponse)
                .toList();
    }
}