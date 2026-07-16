package com.katherinesanders.fitcheck.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.katherinesanders.fitcheck.dto.OutfitRequest;
import com.katherinesanders.fitcheck.dto.OutfitResponse;

@Service
public class OpenAIService {
    private final ChatClient chatClient;

    public OpenAIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public OutfitResponse askPrompt(String prompt) {
        StringBuilder sb = new StringBuilder();

        sb.append(prompt + """
        Generate an outfit recommendation.
        Return ONLY valid JSON.
        Do not include markdown or code fences.

        Use this format:

        {
        "recommendations": [
            {
            "name": "Coral linen button-up shirt",
            "category": "Top",
            "color": "Coral",
            "reason": "The bright coral color captures the tropical theme while remaining appropriate for a coffee shop event."
            },
            {
            "name": "White wide-leg linen pants",
            "category": "Bottom",
            "color": "White",
            "reason": "The lightweight fabric keeps the outfit summery and balances the colorful top."
            },
            {
            "name": "Tan platform sandals",
            "category": "Shoes",
            "color": "Tan",
            "reason": "Comfortable for daytime wear while complementing the island-inspired aesthetic."
            }
        ],
        "colors": [
            "Coral",
            "White",
            "Tan"
        ],
        "textures": [
            "Linen",
            "Crochet"
        ],
        "styles": [
            "Tropical",
            "Experimental",
            "Resort"
        ]
        }
        """);

        return chatClient
                .prompt()
                .user(sb.toString())
                .call()
                .entity(OutfitResponse.class);
    }
}
