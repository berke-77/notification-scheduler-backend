package com.berke.notificationscheduler.mapper;

import com.berke.notificationscheduler.dto.NotificationRequestDTO;
import com.berke.notificationscheduler.dto.NotificationResponseDTO;
import com.berke.notificationscheduler.entity.ScheduledNotification;
import com.berke.notificationscheduler.entity.User;

public class NotificationMapper {

    public static NotificationResponseDTO toResponseDTO(ScheduledNotification notification) {
        return NotificationResponseDTO.builder()
                .id(notification.getId())
                .userId(notification.getUser().getId())
                .username(notification.getUser().getUsername())
                .eventTime(notification.getEventTime())
                .message(notification.getMessage())
                .morningSent(notification.isMorningSent())
                .oneHourSent(notification.isOneHourSent())
                .createdAt(notification.getCreatedAt())
                .build();
    }

    public static ScheduledNotification toEntity(NotificationRequestDTO dto, User user) {
        return ScheduledNotification.builder()
                .user(user)
                .eventTime(dto.getEventTime())
                .message(dto.getMessage())
                .morningSent(false)
                .oneHourSent(false)
                .build();
    }
}