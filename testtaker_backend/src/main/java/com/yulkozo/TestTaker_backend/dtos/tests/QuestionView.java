package com.yulkozo.TestTaker_backend.dtos.tests;

import java.util.List;

public record QuestionView(String id, String text, List<String> options) {}
