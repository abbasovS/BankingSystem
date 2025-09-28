package com.example.bankingsystem.mapper;

import com.example.bankingsystem.dto.UserRequest;
import com.example.bankingsystem.dto.UserResponse;
import com.example.bankingsystem.entity.UserEntity;
import lombok.experimental.UtilityClass;
import org.apache.catalina.User;
@UtilityClass

public class UserMapper {

    public static UserEntity toEntity(UserRequest request) {
         return UserEntity.builder()
                 .name(request.getName())
                 .email(request.getEmail())
                 .address(request.getAddress())
                 .surname(request.getSurname())
                 .phoneNumber(request.getPhoneNumber())
                 .finCode(request.getFinCode())
                 .build();
    }

    public static UserResponse toResponse(UserEntity response) {
       return UserResponse.builder()
                .id(response.getId())
                .name(response.getName())
                .email(response.getEmail())
                .address(response.getAddress())
                .surname(response.getSurname())
                .phoneNumber(response.getPhoneNumber())
               .created(response.getCreated())
               .updated(response.getUpdated())
                .build();
    }
}
