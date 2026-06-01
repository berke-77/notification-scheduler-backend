package com.berke.notificationscheduler.mapper;

import com.berke.notificationscheduler.dto.UserRequestDTO;
import com.berke.notificationscheduler.dto.UserResponseDTO;
import com.berke.notificationscheduler.entity.User;

public class UserMapper {

    public static UserResponseDTO toResponseDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .platform(user.getPlatform())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public static User toEntity(UserRequestDTO dto) {
        return User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .deviceToken(dto.getDeviceToken())
                .platform(dto.getPlatform())
                .build();
    }
}