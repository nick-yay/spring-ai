package com.ai.spring_ai;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

@SpringBootTest
@Disabled("Ignorado temporariamente por falta de créditos na OpenAI para transcrição de áudio")
public class OpenAiTranscriptionModelIT {
    // This is a placeholder for integration tests related to the OpenAI transcription model.
    // You can implement your test cases here to verify the functionality of the transcription model.
    @Autowired
    OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

    @ParameterizedTest
    @CsvSource({
        "Gravando(2).m4a, 1 mais 1",
    })
    public void should_contain_expectedKeywords_when_audioFilesAreProcessed(String fileName, int expectedKeywordCount) {
        var recordingFile = new ClassPathResource("audio/"+fileName);

        var response = openAiAudioTranscriptionModel.call(recordingFile);
        
        assertThat(response).isNotEmpty();
        System.out.println(response);
    }
}