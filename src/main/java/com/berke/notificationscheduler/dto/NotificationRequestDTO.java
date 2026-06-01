package com.berke.notificationscheduler.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequestDTO {

    @NotNull
    private Long userId;

    @NotNull
    @Future
    private LocalDateTime eventTime;

    @NotBlank
    private String message;



}
