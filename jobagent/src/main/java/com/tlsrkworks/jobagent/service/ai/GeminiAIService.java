package com.tlsrkworks.jobagent.service.ai;

import com.tlsrkworks.jobagent.dto.ai.*;
import com.tlsrkworks.jobagent.model.UserProfile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class GeminiAIService implements AIService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public GeminiAIService(WebClient.Builder builder) {
        //this.webClient = builder.build();
        this.webClient = builder
                .baseUrl("https://generativelanguage.googleapis.com")
                .build();
    }

    @Override
    public String generateSearchQuery(UserProfile profile) {

        try {
            String prompt = buildPrompt(profile);

            GeminiRequest request = new GeminiRequest(
                    List.of(
                            new Content(
                                    List.of(
                                            new Part(prompt)
                                    )
                            )
                    )
            );

            GeminiResponse response = webClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/v1beta/models/gemini-2.0-flash:generateContent")
                            .queryParam("key", apiKey)
                            .build())
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .block();


            return response.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();
        }catch (Exception e) {
            return "Java Spring Boot Kafka AWS Hyderabad Remote";
        }

    }

    private String buildPrompt(UserProfile profile) {

        return """
                You are a smart AI job search assistant.

                Generate optimized concise job search keywords.

                Candidate Skills:
                %s

                Experience:
                %s years

                Preferred Location:
                %s

                Return ONLY optimized search keywords.
                """.formatted(
                String.join(", ", profile.getSkills()),
                profile.getExperience(),
                profile.getLocation()
        );
    }
}