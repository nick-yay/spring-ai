package com.ai.spring_ai.config;

import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.transcription.AudioTranscription;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;

@Configuration
@Profile("local")
public class TranscriptionModelStubConfig {

    @Bean
    @Primary
    public TranscriptionModel transcriptionModelStub() {
        return new TranscriptionModel() {
            @Override
            public AudioTranscriptionResponse call(AudioTranscriptionPrompt prompt) {
                return new AudioTranscriptionResponse(
                    new AudioTranscription("Transcrição simulada com sucesso!")
                );
            }

            public String transcribe(Resource audioFile) {
                return "Transcrição simulada com sucesso para o arquivo de áudio enviado!";
            }
        };
    }
}