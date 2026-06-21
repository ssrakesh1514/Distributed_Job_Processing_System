package com.rakesh.jobprocessor.controller;

import com.rakesh.jobprocessor.dto.JobRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.rakesh.jobprocessor.service.JobService;
import com.rakesh.jobprocessor.entity.Job;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class JobController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Rakesh";
    }
    @PostMapping("/jobs")
    public Job createJob(@RequestBody JobRequest request) {

        return jobService.createJob(
                request.getJobType(),
                request.getPayload()
        );
    }
    @GetMapping("/jobs")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }
    @GetMapping("/jobs/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }
    @PostMapping("/jobs/{id}/process")
    public String processJob(@PathVariable Long id) {

        jobService.processJobAsync(id);

        return "Processing Started";
    }

}