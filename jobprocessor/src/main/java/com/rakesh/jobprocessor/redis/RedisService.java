package com.rakesh.jobprocessor.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    public RedisService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void pushJob(Long jobId) {

        redisTemplate.opsForList()
                .rightPush("job-queue", String.valueOf(jobId));
    }
}
