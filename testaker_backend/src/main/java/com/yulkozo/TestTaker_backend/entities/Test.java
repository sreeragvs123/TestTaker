package com.yulkozo.TestTaker_backend.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document("tests")
public class Test {
    @Id
    private String id;
    private String title;
    private String teacherId;
    private int durationMinutes;
    private List<Question> questions;
}