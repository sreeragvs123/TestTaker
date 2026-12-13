package com.yulkozo.TestTaker_backend.controllers;

import com.yulkozo.TestTaker_backend.dtos.tests.CreateTestRequest;
import com.yulkozo.TestTaker_backend.dtos.tests.TestResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tests")
public class TestController {

    private final TestService service;

    public TestController(TestService service) {
        this.service = service;
    }

    @PostMapping
    public TestResponse create(@Valid @RequestBody CreateTestRequest req) {
        return service.create(req);
    }

    @GetMapping("/{id}")
    public TestResponse get(@PathVariable String id) {
        return service.getForStudent(id);
    }
}
