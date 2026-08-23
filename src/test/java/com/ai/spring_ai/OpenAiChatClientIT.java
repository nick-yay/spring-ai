package com.ai.spring_ai;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/*@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiChatClientIT {
    @Autowired
    OpenAiChatModel openAiChatModel;

    @Test
    void should_executeSum_whenPrompted(){
        var chatClient = ChatClient.builder(openAiChatModel).defaultSystem("").build();
        
        var response = chatClient.prompt("Some 10+20, depois subtraia 30 e retorne o resultado final")
        .call().content();

        assertThat(response).contains("0");
        System.out.println(response);
        
    }
}
*/
@SpringBootTest
public class OpenAiChatClientIT {
    
    @Autowired
    ChatModel chatModel;

    @Test
    void should_executeSum_whenPrompted(){
        var chatClient = ChatClient.builder(chatModel).defaultSystem("").build();
        
        var response = chatClient.prompt("Some 10+20, depois subtraia 30 e retorne o resultado final")
        .call().content();

        assertThat(response).contains("0");
        System.out.println(response);
    }
}