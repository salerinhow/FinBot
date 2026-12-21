package br.com.finbot.controller;

import br.com.finbot.dto.ChatRequest;
import br.com.finbot.dto.ChatResponse;
import br.com.finbot.service.AiService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String response = aiService.sendMessage(request.getMessage());

        return new ChatResponse(response);
    }
}