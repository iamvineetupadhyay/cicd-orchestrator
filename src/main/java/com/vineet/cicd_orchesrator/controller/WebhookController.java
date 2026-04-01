package com.vineet.cicd_orchesrator.controller;

import com.vineet.cicd_orchesrator.model.WebhookPayload;
import com.vineet.cicd_orchesrator.service.WebhookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
@RequiredArgsConstructor
@Slf4j
public class WebhookController {

    private final WebhookService webhookService;

    @PostMapping("/github")
    public ResponseEntity<String> receiveWebhook(
            @RequestBody WebhookPayload payload,
            @RequestHeader(value = "X-GitHub-Event",
                    defaultValue = "push") String event) {

        log.info("Webhook received — Event: {}", event);
        webhookService.processWebhook(payload);
        return ResponseEntity.ok("Pipeline triggered! 🚀");
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("CI/CD Orchestrator is running! ✅");
    }
}