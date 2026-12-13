package com.yulkozo.TestTaker_backend.dtos.attempts;

import java.time.Instant;

public record AttemptResponse(
        String id,
        String testId,
        Instant startedAt,
        Instant deadline,
        AttemptStatus status) {}