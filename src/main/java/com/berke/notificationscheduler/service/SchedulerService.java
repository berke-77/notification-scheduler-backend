package com.berke.notificationscheduler.service;

import com.berke.notificationscheduler.entity.ScheduledNotification;
import com.berke.notificationscheduler.repository.ScheduledNotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final NotificationService notificationService;
    private final ScheduledNotificationRepository scheduledNotificationRepository;

    @Transactional
    @Scheduled(cron = "0 0 7 * * *")
    public void sendMorningNotifications() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = now.toLocalDate().atTime(23, 59, 59);

        List<ScheduledNotification> notifications = scheduledNotificationRepository
                .findByEventTimeBetweenAndMorningSentFalse(startOfDay, endOfDay);

        for (ScheduledNotification notification : notifications) {
            notificationService.sendNotification(notification);
            notification.setMorningSent(true);
            scheduledNotificationRepository.save(notification);
        }

        log.info("Sabah bildirimi gönderildi: {} adet", notifications.size());
    }

    @Transactional
    @Scheduled(fixedRate = 10000)
    public void sendOneHourNotifications() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneHourLater = now.plusMinutes(10);

        List<ScheduledNotification> notifications = scheduledNotificationRepository
                .findByEventTimeBetweenAndOneHourSentFalse(now, oneHourLater);

        for (ScheduledNotification notification : notifications) {
            notificationService.sendNotification(notification);
            notification.setOneHourSent(true);
            scheduledNotificationRepository.save(notification);
        }

        log.info("1 saat kala bildirimi gönderildi: {} adet", notifications.size());
    }


}