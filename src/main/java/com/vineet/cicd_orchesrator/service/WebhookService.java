package com.vineet.cicd_orchesrator.service;

import com.vineet.cicd_orchesrator.model.WebhookPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class WebhookService {

    public void processWebhook(WebhookPayload payload) {

        String branch = payload.getRef()
                .replace("refs/heads/", "");
        String repo = payload.getRepository().getFull_name();
        String commit = payload.getAfter();
        String pusher = payload.getPusher().getName();

        log.info("═══════════════════════════════════");
        log.info("🚀 NEW PIPELINE TRIGGERED!");
        log.info("📦 Repo    : {}", repo);
        log.info("🌿 Branch  : {}", branch);
        log.info("📝 Commit  : {}", commit);
        log.info("👤 Pusher  : {}", pusher);
        log.info("═══════════════════════════════════");
    }
}