package com.yulkozo.TestTaker_backend.controllers;

import com.yulkozo.TestTaker_backend.dtos.attempts.AnswerRequest;
import com.yulkozo.TestTaker_backend.dtos.attempts.AttemptResponse;
import com.yulkozo.TestTaker_backend.dtos.attempts.AttemptStateResponse;
import com.yulkozo.TestTaker_backend.dtos.attempts.StartAttemptRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/attempts")
public class AttemptController {

    private final AttemptService service;

    public AttemptController(AttemptService service) {
        this.service = service;
    }

    @PostMapping
    public AttemptResponse start(@Valid @RequestBody StartAttemptRequest req) {
        return service.start(req);
    }

    @PostMapping("/{id}/answers")
    public void saveAnswer(@PathVariable String id, @Valid @RequestBody AnswerRequest req) {
        service.saveAnswer(id, req);
    }

    @PostMapping("/{id}/submit")
    public void submit(@PathVariable String id) {
        service.submit(id);
    }

    @GetMapping("/{id}/state")
    public AttemptStateResponse state(@PathVariable String id) {
        return service.getState(id);
    }
}