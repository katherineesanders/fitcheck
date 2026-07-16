package com.katherinesanders.fitcheck.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.katherinesanders.fitcheck.dto.OutfitRequest;
import com.katherinesanders.fitcheck.dto.OutfitResponse;
import com.katherinesanders.fitcheck.service.OutfitService;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private OutfitService outfitService;
    
    public RecommendationController(OutfitService outfitService) {
        this.outfitService = outfitService;
    }

    @GetMapping
    public List<OutfitResponse> getRecommendations() {
        return outfitService.getRecommendations();
    }

    @PostMapping("/generate")
    public OutfitResponse giveOutfits(@RequestBody OutfitRequest request) {
        return outfitService.generateOutfits(request);
    }
}
