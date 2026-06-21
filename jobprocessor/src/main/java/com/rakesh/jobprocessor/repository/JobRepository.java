package com.rakesh.jobprocessor.repository;

import com.rakesh.jobprocessor.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
