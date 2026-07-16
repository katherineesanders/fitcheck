package com.katherinesanders.fitcheck.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.katherinesanders.fitcheck.dto.ClothingItem;
import com.katherinesanders.fitcheck.dto.OutfitRequest;
import com.katherinesanders.fitcheck.dto.OutfitResponse;

@Service
public class OutfitService {
    @Autowired
    private OpenAIService openAiService;

    private String buildPrompt(OutfitRequest request) {
        StringBuilder prompt = new StringBuilder();

        if (request.getIsTrip() == true) {
            prompt.append("Plan outfits for a trip.\n");
            prompt.append("Destination: ")
                .append(request.getLocation())
                .append("\n");

            prompt.append("Activities: ")
                .append(request.getActivities())
                .append("\n");
        }

        if (request.getIsEvent() == true) {
            prompt.append("Plan an outfit for an event.\n");
            prompt.append("Event: ")
                .append(request.getEvent())
                .append("\n");

            prompt.append("Theme: ")
                .append(request.getTheme())
                .append("\n");
        }

        prompt.append("Style: ")
            .append(request.getStyle());

        return prompt.toString();
    }

    public List<OutfitResponse> getRecommendations() {
        OutfitResponse response = new OutfitResponse(null, null, null, null);
        List<OutfitResponse> temp = new ArrayList<>();
        temp.add(response);
        return temp;
    }

    public OutfitResponse generateOutfits(OutfitRequest request) {
        // process
        String finalPrompt = buildPrompt(request);
        // OutfitResponse response = new OutfitResponse(null, null, null, null);
        return openAiService.askPrompt(finalPrompt);
    }
}