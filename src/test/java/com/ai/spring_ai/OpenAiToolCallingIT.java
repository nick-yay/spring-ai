package com.ai.spring_ai;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OpenAiToolCallingIT {
    
    @Autowired
    ChatModel chatModel;

    static class MathTool {
        @Tool(description = "somar")
        public int sum(int a, int b) {
            return a + b;
        }

        @Tool(description = "subtrair")
        public int subtract(int a, int b) {
            return a - b;
        }
    }

    @Test
    void should_executeSum_whenPrompted(){
        var chatClient = ChatClient.builder(chatModel).defaultSystem("")
        .defaultTools(new MathTool()).build();
        
        var response = chatClient.prompt("Some 10+20, depois subtraia 30 e retorne o resultado final")
        .call().content();

        assertThat(response).contains("0");
        System.out.println(response);
    }
}