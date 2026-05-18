package com.tlsrkworks.jobagent.controller;

import com.tlsrkworks.jobagent.service.ai.AIService;
import com.tlsrkworks.jobagent.model.UserProfile;
import com.tlsrkworks.jobagent.service.ai.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/query")
    public String generateQuery(@RequestBody UserProfile profile) {

        return aiService.generateSearchQuery(profile);
    }
}