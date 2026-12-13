package com.yulkozo.TestTaker_backend.dtos.attempts;

import jakarta.validation.constraints.NotBlank;

public record AnswerRequest(
        @NotBlank String questionId,
        @NotBlank String answer) {}