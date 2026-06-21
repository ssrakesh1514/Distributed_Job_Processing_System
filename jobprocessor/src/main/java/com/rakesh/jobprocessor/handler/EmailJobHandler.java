package com.rakesh.jobprocessor.handler;

import com.rakesh.jobprocessor.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class EmailJobHandler implements JobHandler {

    @Override
    public void process(Job job) {

        System.out.println(
                "Sending Email : "
                        + job.getPayload()
        );
    }

    @Override
    public String getJobType() {
        return "EMAIL";
    }
}
