package com.example.ragprojectlangchain4j.service;

import dev.langchain4j.data.image.Image;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatLanguageModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Base64;
import java.util.List;

@Service
public class ImageService {

    @Autowired
    private ChatLanguageModel geminiVisionModel;

    public String askImage(String question, MultipartFile imageFile) throws Exception {

        // Convert image to Base64 String
        String base64Image = Base64.getEncoder()
                .encodeToString(imageFile.getBytes());

        // Create image object
        Image image = Image.builder()
                .base64Data(base64Image)
                .mimeType(imageFile.getContentType())
                .build();

        // Create message contents
        TextContent textContent = new TextContent(question);
        ImageContent imageContent = new ImageContent(image);

        // Create multimodal user message
        UserMessage userMessage = UserMessage.from(
                List.of(textContent, imageContent)
        );

        // Generate response
        return geminiVisionModel.generate(userMessage)
                .content()
                .text();
    }
}