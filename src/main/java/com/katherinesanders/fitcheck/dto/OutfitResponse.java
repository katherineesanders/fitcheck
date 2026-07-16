package com.katherinesanders.fitcheck.dto;

import com.katherinesanders.fitcheck.dto.OutfitResponse;

import java.util.List;

public class OutfitResponse {
    public List<ClothingItem> recommendations;
    public List<String> colors;
    public List<String> textures;
    public List<String> styles;

    public OutfitResponse() {}

    public OutfitResponse(
            List<ClothingItem> recommendations, 
            List<String> colors,
            List<String> textures, 
            List<String> styles) {
        this.recommendations = recommendations;
        this.colors = colors;
        this.textures = textures;
        this.styles = styles;
    }
}
