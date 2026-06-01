package com.berke.notificationscheduler.repository;

import com.berke.notificationscheduler.entity.ScheduledNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ScheduledNotificationRepository extends JpaRepository<ScheduledNotification,Long> {

    List<ScheduledNotification> findByEventTimeBetweenAndMorningSentFalse(LocalDateTime start, LocalDateTime end);
    List<ScheduledNotification> findByEventTimeBetweenAndOneHourSentFalse(LocalDateTime start, LocalDateTime end);

}
