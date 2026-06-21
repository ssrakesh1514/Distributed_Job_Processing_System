package com.rakesh.jobprocessor.handler;

import com.rakesh.jobprocessor.entity.Job;

public interface JobHandler {

    void process(Job job);

    String getJobType();
}
