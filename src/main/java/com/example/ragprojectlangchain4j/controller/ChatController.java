package com.example.ragprojectlangchain4j.controller;

import com.example.ragprojectlangchain4j.service.RagService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final RagService ragService;

    public ChatController(RagService ragService) {
        this.ragService = ragService;
    }

    @GetMapping
    public String chat(@RequestParam String query) {
        return ragService.ask(query);
    }
}
