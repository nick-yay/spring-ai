package com.ai.spring_ai;

import org.springframework.ai.chat.model.ChatModel; // Mudei para a interface genérica
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatModelController {
    
    private final ChatModel chatModel; // Agora usa ChatModel

    public ChatModelController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/chat-model")
    String chat(@RequestParam(value = "prompt", defaultValue = "Olá") String prompt) {
        return this.chatModel.call(prompt);
    }
}