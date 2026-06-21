package com.rakesh.jobprocessor.worker;

import com.rakesh.jobprocessor.service.JobService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class JobWorker {

    private final StringRedisTemplate redisTemplate;
    private final JobService jobService;

    public JobWorker(StringRedisTemplate redisTemplate,
                     JobService jobService) {

        this.redisTemplate = redisTemplate;
        this.jobService = jobService;
    }

    @Scheduled(fixedRate = 5000)
    public void processQueue() {

        String jobId = redisTemplate.opsForList()
                .leftPop("job-queue");

        if (jobId != null) {

            System.out.println("Processing Job : " + jobId);

            jobService.processJobAsync(Long.parseLong(jobId));
        }
    }
}