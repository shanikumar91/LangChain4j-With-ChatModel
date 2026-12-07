package com.example.service;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.nio.file.Path;
import java.time.Duration;

public class ChatHelper {
    public static String getResponse(String input){
        ChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("moondream:latest")
                .timeout(Duration.ofMinutes(5))
                .temperature(0.7)
                .build();

//        AiMessage aiMessage = AiMessage.from("Hello Krishna, how can i help you");
//        UserMessage userInputMessage = UserMessage.from(input);
//        ChatResponse chatResponse = model.chat(aiMessage, userInputMessage);
//        return chatResponse.aiMessage().text();


//        For Image Content
//        Path imagePath = Path.of("C:/Users/DELL/OneDrive/Pictures/shani.jpg");
//        UserMessage userInputMessage = UserMessage.from(
//                TextContent.from(input),
//                ImageContent.from(imagePath, "image/jpeg"));
//        ChatResponse chatResponse = model.chat(userInputMessage);
//        return chatResponse.aiMessage().text();


        UserMessage userInputMessage = UserMessage.from(TextContent.from(input));
        ChatResponse chatResponse = model.chat(userInputMessage);
        System.out.println(chatResponse.finishReason().name());
        System.out.println(chatResponse.tokenUsage().totalTokenCount());
        return chatResponse.aiMessage().text();

    }
}
