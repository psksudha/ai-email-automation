package com.sudha.aiemail.controller;

import com.sudha.aiemail.dto.AiStructuredResponse;
import com.sudha.aiemail.dto.EmailRequest;
import com.sudha.aiemail.service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/emails")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/generate")
    public ResponseEntity<AiStructuredResponse> generateReply(@Valid @RequestBody EmailRequest request) {
        AiStructuredResponse response = emailService.generateEmailReply(request.getEmailContent());
        return ResponseEntity.ok(response);
    }
}