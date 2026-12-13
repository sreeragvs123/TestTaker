package com.yulkozo.TestTaker_backend.dtos.tests;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateTestRequest(
        @NotBlank String title,
        @NotBlank String teacherId,
        @Min(1) int durationMinutes,
        @NotEmpty List<@Valid QuestionRequest> questions) {}