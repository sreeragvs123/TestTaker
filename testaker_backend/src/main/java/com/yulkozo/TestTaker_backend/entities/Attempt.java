package com.yulkozo.TestTaker_backend.entities;

import com.yulkozo.TestTaker_backend.entities.enums.AttemptStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Data
@Document("attempts")
public class Attempt {
    @Id
    private String id;           // also the Temporal workflow ID
    private String testId;
    private String studentId;
    private Instant startedAt;
    private Instant deadline;
    private Map<String, String> answers;
    private Integer score;
    private AttemptStatus status;
}