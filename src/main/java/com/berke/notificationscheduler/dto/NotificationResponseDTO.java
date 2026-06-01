package com.berke.notificationscheduler.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponseDTO {
    private Long id;
    private Long userId;
    private String username;
    private LocalDateTime eventTime;
    private String message;
    private boolean morningSent;
    private boolean oneHourSent;
    private LocalDateTime createdAt;
}