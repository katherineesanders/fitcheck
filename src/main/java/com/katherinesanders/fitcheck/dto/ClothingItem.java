package com.katherinesanders.fitcheck.dto;

public class ClothingItem {
    public String name;
    public String category;
    public String color;
    public String reason;

    public ClothingItem() {}

    public ClothingItem(String name, String category, String color, String reason) {
        this.name = name;
        this.category = category;
        this.color = color;
        this.reason = reason;
    }
}
