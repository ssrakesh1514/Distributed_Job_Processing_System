package com.rakesh.jobprocessor.service;
import com.rakesh.jobprocessor.repository.JobRepository;
import java.util.Optional;
import com.rakesh.jobprocessor.entity.Job;
import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Async;
import com.rakesh.jobprocessor.redis.RedisService;
import com.rakesh.jobprocessor.factory.JobHandlerFactory;
import com.rakesh.jobprocessor.handler.JobHandler;
import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final RedisService redisService;
    private final JobHandlerFactory jobHandlerFactory;
    public JobService(JobRepository jobRepository,
                      RedisService redisService, JobHandlerFactory jobHandlerFactory) {

        this.jobRepository = jobRepository;
        this.redisService = redisService;
        this.jobHandlerFactory = jobHandlerFactory;
    }

    public Job createJob(String jobType, String payload) {

        Job job = new Job();

        job.setJobType(jobType);
        job.setPayload(payload);
        job.setStatus("PENDING");
        job.setRetryCount(0);
        Job savedJob = jobRepository.save(job);

        redisService.pushJob(savedJob.getId());

        return savedJob;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
    public Job getJobById(Long id) {

        Optional<Job> job = jobRepository.findById(id);

        return job.orElse(null);
    }
    public Job processJob(Long id) {

        Job job = getJobById(id);

        if (job != null) {
            job.setStatus("PROCESSING");
            jobRepository.save(job);
            try {
                Thread.sleep(3000);

                job.setStatus("SUCCESS");
                jobRepository.save(job);
            } catch (Exception e) {
                job.setStatus("FAILED");
                jobRepository.save(job);
            }
        }

        return job;
    }
    @Async
    public void processJobAsync(Long id) {

        Job job = getJobById(id);

        if (job != null) {

            job.setStatus("PROCESSING");
            jobRepository.save(job);
            JobHandler handler =
                    jobHandlerFactory.getHandler(
                            job.getJobType()
                    );

            if (handler != null) {
                handler.process(job);
            }

            try {

                Thread.sleep(5000);

                if (Math.random() < 0.5) {
                    throw new RuntimeException("Job Failed");
                }

                job.setStatus("SUCCESS");
                jobRepository.save(job);

            } catch (Exception e) {

                job.setRetryCount(job.getRetryCount() + 1);

                if (job.getRetryCount() < 3) {

                    job.setStatus("PENDING");
                    jobRepository.save(job);

                    redisService.pushJob(job.getId());

                    System.out.println(
                            "Retrying Job "
                                    + job.getId()
                                    + " Attempt "
                                    + job.getRetryCount()
                    );

                } else {

                    job.setStatus("FAILED");
                    jobRepository.save(job);

                    System.out.println(
                            "Job "
                                    + job.getId()
                                    + " Failed After 3 Attempts"
                    );
                }
            }
        }
    }
}