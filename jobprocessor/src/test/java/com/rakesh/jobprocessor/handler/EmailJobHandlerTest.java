package com.rakesh.jobprocessor.handler;

import com.rakesh.jobprocessor.entity.Job;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmailJobHandlerTest {

    @Test
    void shouldReturnEmailJobType() {

        EmailJobHandler handler =
                new EmailJobHandler();

        assertEquals(
                "EMAIL",
                handler.getJobType()
        );
    }
}
