package com.yulkozo.TestTaker_backend.dtos.attempts;

import java.util.Map;

public record AttemptStateResponse(
        Map<String, String> answers,
        long remainingMillis,
        boolean submitted) {}