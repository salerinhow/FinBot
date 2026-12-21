package br.com.finbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String sendMessage(String message) {

        return chatClient.prompt()
                .system("Você é o FinBot, um assistente financeiro. "
                        + "Responda sempre em português brasileiro.")
                .user(message)
                .call()
                .content();
    }
}
