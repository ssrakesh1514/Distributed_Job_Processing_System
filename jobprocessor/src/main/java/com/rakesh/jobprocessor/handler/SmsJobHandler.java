package com.rakesh.jobprocessor.handler;

import com.rakesh.jobprocessor.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class SmsJobHandler implements JobHandler {

    @Override
    public void process(Job job) {

        System.out.println(
                "Sending SMS : "
                        + job.getPayload()
        );
    }

    @Override
    public String getJobType() {
        return "SMS";
    }
}