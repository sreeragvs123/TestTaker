package com.yulkozo.TestTaker_backend.dtos.attempts;
import jakarta.validation.constraints.NotBlank;


public record StartAttemptRequest(
        @NotBlank String testId,
        @NotBlank String studentId) {}