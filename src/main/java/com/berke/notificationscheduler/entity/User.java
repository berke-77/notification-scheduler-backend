package com.berke.notificationscheduler.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String username;

    @Column(nullable = false,unique = true,length = 100)
    private String email;

    @Column(name ="device_token",length = 500)
    private String deviceToken;

    @Column(length = 10)
    private String platform;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;



}
