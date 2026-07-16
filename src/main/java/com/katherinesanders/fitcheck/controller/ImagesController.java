package com.katherinesanders.fitcheck.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.katherinesanders.fitcheck.dto.UploadedImage;

@RestController
@RequestMapping("/api/images")
public class ImagesController {
    // drop images and analyze them

    @PostMapping("/analyze")
    public String giveImages(@RequestBody List<UploadedImage> images) {
        return "Images received";
    }
}
