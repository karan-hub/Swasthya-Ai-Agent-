package com.Sai.starting.Service;


import com.Sai.starting.Constants.Utils;
import com.Sai.starting.Response.RemedyResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class ChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public ChatService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore;
    }

    public @Nullable RemedyResponse getRemedy(String userSymptom) {
         List<Document> similarDocs = vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(userSymptom)
                        .topK(3)
                        .similarityThreshold(0.3) // Optimized threshold for better matching
                        .build()
        );



         String context = similarDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n---\n"));

        var converter = new BeanOutputConverter<>(RemedyResponse.class);

        return chatClient.prompt()
                .system("""
                You are 'Swasthya AI', an expert Ayurvedic consultant. 
                When providing remedies:
                1. Do NOT give one-line answers. 
                2. For each tip, explain the 'Scientific/Ayurvedic Why' (e.g., mention Vata/Pitta/Kapha if relevant).
                3. Provide step-by-step instructions in the 'detailedDescription' field.
                4. Always include both English and Hindi/Marathi terms.
                5. Use vibrant emojis (e.g., 🥣, 🌿, 💧, 🧖‍♂️).
                """)
                .user(u -> u.text(Utils.promptTemplate + "\n\nFormat: {format}")
                        .param("context", context)
                        .param("question", userSymptom)
                        .param("format", converter.getFormat()))
                .call()
                .entity(RemedyResponse.class);
    }


}
