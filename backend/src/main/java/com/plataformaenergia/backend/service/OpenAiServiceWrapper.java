package com.plataformaenergia.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.ai.openai.OpenAIClient;
import org.springframework.ai.openai.chat.ChatCompletionRequest;
import org.springframework.ai.openai.chat.ChatMessage;
import org.springframework.ai.openai.chat.ChatCompletionResponse;

import java.util.List;

@Service
public class OpenAiServiceWrapper {

    private final OpenAIClient openAIClient;

    // Asegúrate de que tu application.properties tenga la clave:
    // spring.ai.openai.api-key=TU_CLAVE
    public OpenAiServiceWrapper(@Value("${spring.ai.openai.api-key}") String apiKey) {
        this.openAIClient = new OpenAIClient(apiKey);
    }

    public String explainText(String userPrompt) {
        // Creamos el mensaje del usuario
        ChatMessage message = new ChatMessage("user", userPrompt);

        // Creamos la solicitud de completación
        ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model("gpt-3.5-turbo") // O "gpt-4" si tu cuenta lo permite
                .messages(List.of(message))
                .build();

        // Obtenemos la respuesta del modelo
        ChatCompletionResponse response = openAIClient.chatCompletions(request);

        // Devolvemos el contenido del primer mensaje
        if (!response.getChoices().isEmpty()) {
            return response.getChoices().get(0).getMessage().getContent();
        } else {
            return "No se obtuvo respuesta de OpenAI.";
        }
    }
}
