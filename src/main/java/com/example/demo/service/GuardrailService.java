package com.example.demo.service;

import java.time.Duration;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuardrailService {

    private final RedisTemplate<String, Object> redisTemplate;

    public boolean allowBotReply(Long postId, Long botId, Long userId, int depth) {

        String botCountKey = "post:" + postId + ":bot_count";
        Long count = redisTemplate.opsForValue().increment(botCountKey);

        if (count > 100) {
            return false;
        }

        if (depth > 20) {
            return false;
        }

        String cooldownKey = "cooldown:bot_" + botId + ":user_" + userId;

        Boolean exists = redisTemplate.hasKey(cooldownKey);

        if (Boolean.TRUE.equals(exists)) {
            return false;
        }

        redisTemplate.opsForValue().set(cooldownKey, "1", Duration.ofMinutes(10));

        return true;
    }
}
