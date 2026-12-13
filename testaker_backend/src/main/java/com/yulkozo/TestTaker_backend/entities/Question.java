package com.yulkozo.TestTaker_backend.entities;

import lombok.Data;

import java.util.List;

@Data
public class Question {
    private String id;               // generate with UUID when creating
    private String text;
    private List<String> options;
    private String correctAnswer;
}