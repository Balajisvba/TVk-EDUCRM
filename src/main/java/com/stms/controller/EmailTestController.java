package com.stms.controller;

import com.stms.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailTestController {

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestParam String to,
                                    @RequestParam String subject,
                                    @RequestParam(required = false, defaultValue = "Hello") String body) {
        emailService.sendEmail(to, subject, body);
        return ResponseEntity.ok().body(java.util.Map.of("status", "SENT"));
    }
}

