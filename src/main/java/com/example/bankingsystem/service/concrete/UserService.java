package com.example.bankingsystem.service.concrete;

import com.example.bankingsystem.dto.UserRequest;
import com.example.bankingsystem.dto.UserResponse;
import com.example.bankingsystem.entity.UserEntity;

import java.util.List;

public interface UserService {

     UserResponse createUser(UserRequest request);
     List<UserResponse> getAllUsers();
     UserResponse getUserById(Long id);
     UserResponse updateUser(Long id, UserRequest request);
     void deleteUser(Long id);
}
