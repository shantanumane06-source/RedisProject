package com.example.demo.service;

import java.time.Duration;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final RedisTemplate<String, Object> redisTemplate;

    public void handleNotification(Long userId, String message) {

        String cooldownKey = "notif:cooldown:user:" + userId;

        if (Boolean.TRUE.equals(redisTemplate.hasKey(cooldownKey))) {
            redisTemplate.opsForList().rightPush(
                "user:" + userId + ":pending_notifs", message);
        } else {
            System.out.println("Push Notification Sent");

            redisTemplate.opsForValue().set(
                cooldownKey, "1", Duration.ofMinutes(15));
        }
    }
}
