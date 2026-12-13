package com.yulkozo.TestTaker_backend.dtos.tests;

import java.util.List;

public record TestResponse(
        String id,
        String title,
        int durationMinutes,
        List<QuestionView> questions) {}