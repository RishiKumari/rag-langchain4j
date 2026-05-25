package com.example.ragprojectlangchain4j.controller;

import com.example.ragprojectlangchain4j.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class ImageChatController {

    @Autowired
    private ImageService imageService;

    @PostMapping(value = "/image-chat", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String imageChat(
            @RequestParam("image") MultipartFile image,
            @RequestParam("request") String request
    ) throws Exception {

        return imageService.askImage(request, image);    }
}