package com.berke.notificationscheduler.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {
    @NotBlank
    private String username;

    @NotBlank
    @Email
    private String email;

    private String deviceToken;
    private String platform;
}
