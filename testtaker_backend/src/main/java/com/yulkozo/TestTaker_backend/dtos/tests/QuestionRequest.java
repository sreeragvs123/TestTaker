package com.yulkozo.TestTaker_backend.dtos.tests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record QuestionRequest(
        @NotBlank String text,
        @NotEmpty List<String> options,
        @NotBlank String correctAnswer) {}