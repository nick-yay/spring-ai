package com.ai.spring_ai.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.Generation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("local") // Ativa apenas quando o perfil 'local' estiver rodando
public class ChatModelStubConfig {

    @Bean
    @Primary
    public ChatModel chatModelStub() {
        return new ChatModel() {
            @Override
            public ChatResponse call(Prompt prompt) {
                // Proteção para evitar erro caso o prompt venha nulo
                String userMessage = (prompt != null && prompt.getContents() != null) 
                    ? prompt.getContents() 
                    : "Mensagem vazia";
                
                String simulatedReply = "Olá! Esta é uma resposta simulada (Stub). Sua mensagem foi: " + userMessage;
                
                AssistantMessage assistantMessage = new AssistantMessage(simulatedReply);
                Generation generation = new Generation(assistantMessage);
                
                return new ChatResponse(java.util.List.of(generation));
            }
        };
    }
}