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
@Table(name = "scheduled_notifications")
public class ScheduledNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "event_time",nullable = false)
    private LocalDateTime eventTime;

    @Column(nullable = false,length = 500)
    private String message;

    @Column(name = "morning_sent")
    private boolean morningSent;

    @Column(name ="one_hour_sent")
    private boolean oneHourSent;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
