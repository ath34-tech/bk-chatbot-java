package com.bot.bot.service;

import com.bot.bot.client.GeminiClient;
import com.bot.bot.client.QdrantClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final GeminiClient gemini;
    private final QdrantClient qdrant;



    public String ask(String question) {

        List<Double> qVec = gemini.embed(question);
        var results = qdrant.search(qVec, 3);

        String context = results.stream()
                .map(r -> {
                    Map<?, ?> payload = (Map<?, ?>) r.get("payload");
                    return payload != null ? payload.get("text").toString() : "";
                })
                .filter(s -> !s.isBlank())
                .collect(Collectors.joining("\n"));

        if (context.isBlank()) {
            return "No relevant context found.";
        }

        String prompt = """
        Answer ONLY using the context below.

        Context:
        %s

        Question: %s
        """.formatted(context, question);

        return gemini.chat(prompt);
    }
}
