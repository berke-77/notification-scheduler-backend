package com.berke.notificationscheduler.service;

import com.berke.notificationscheduler.dto.NotificationRequestDTO;
import com.berke.notificationscheduler.dto.NotificationResponseDTO;
import com.berke.notificationscheduler.dto.UserRequestDTO;
import com.berke.notificationscheduler.dto.UserResponseDTO;
import com.berke.notificationscheduler.entity.ScheduledNotification;
import com.berke.notificationscheduler.entity.User;
import com.berke.notificationscheduler.exception.ResourceNotFoundException;
import com.berke.notificationscheduler.mapper.NotificationMapper;
import com.berke.notificationscheduler.mapper.UserMapper;
import com.berke.notificationscheduler.repository.ScheduledNotificationRepository;
import com.berke.notificationscheduler.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final UserRepository userRepository;
    private final ScheduledNotificationRepository scheduledNotificationRepository;

    public UserResponseDTO createUser(UserRequestDTO request) {
        User user = UserMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return UserMapper.toResponseDTO(savedUser);
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public NotificationResponseDTO createNotification(NotificationRequestDTO request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı"));

        ScheduledNotification notification = NotificationMapper.toEntity(request, user);
        ScheduledNotification saved = scheduledNotificationRepository.save(notification);
        return NotificationMapper.toResponseDTO(saved);
    }

    @Transactional
    public List<NotificationResponseDTO> getAllNotifications() {
        return scheduledNotificationRepository.findAll()
                .stream()
                .map(NotificationMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void sendNotification(ScheduledNotification notification) {
        String platform = notification.getUser().getPlatform();
        if (platform.equals("ANDROID")) {
            log.info("FCM ile bildirim gönderildi -> Kullanıcı: {} | Mesaj: {}",
                    notification.getUser().getUsername(),
                    notification.getMessage());
        } else if (platform.equals("IOS")) {
            log.info("APNs ile bildirim gönderildi -> Kullanıcı: {} | Mesaj: {}",
                    notification.getUser().getUsername(),
                    notification.getMessage());
        }
    }
}