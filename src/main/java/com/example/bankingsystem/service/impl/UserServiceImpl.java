package com.example.bankingsystem.service.impl;

import com.example.bankingsystem.dto.UserRequest;
import com.example.bankingsystem.dto.UserResponse;
import com.example.bankingsystem.entity.UserEntity;
import com.example.bankingsystem.exception.AlreadyTaken;
import com.example.bankingsystem.exception.NotFoundException;
import com.example.bankingsystem.mapper.UserMapper;
import com.example.bankingsystem.repository.UserRepository;
import com.example.bankingsystem.service.concrete.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static lombok.AccessLevel.*;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;

    @Override
    public UserResponse createUser(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())) {
            throw new AlreadyTaken("Email already exists");
        }
        UserEntity save = userRepository.save(UserMapper.toEntity(request));
        return UserMapper.toResponse(save);

    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        UserEntity userEntity = fetchUserIfExist(id);
       userRepository.save(userEntity);
       return UserMapper.toResponse(userEntity);
    }

    @Override
    public UserResponse getUserById(Long id) {
        UserEntity userEntity = fetchUserIfExist(id);
        return UserMapper.toResponse(userEntity);
    }

    @Override
    public void deleteUser(Long id) {
        UserEntity userEntity = fetchUserIfExist(id);
        userRepository.save(userEntity);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(UserMapper::toResponse).collect(Collectors.toList());
    }

    private UserEntity fetchUserIfExist(Long id) {
        return userRepository.findById(id).orElseThrow(() ->
                new NotFoundException("User not found: " + id));
    }
}
