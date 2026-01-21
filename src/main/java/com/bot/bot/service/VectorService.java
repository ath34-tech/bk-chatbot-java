package com.bot.bot.service;

import com.bot.bot.client.GeminiClient;
import com.bot.bot.client.QdrantClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VectorService {

    private final GeminiClient geminiClient;
    private final QdrantClient qdrantClient;



    public void processFile(String filename) {
        try {
            Path path = Paths.get("data/" + filename);
            String text = Files.readString(path);

            // split large text safely
            List<String> chunks = chunk(text, 8000);

            for (String chunk : chunks) {
                List<Double> vector = geminiClient.embed(chunk);

                // Qdrant only allows UUID or number
                String id = UUID.randomUUID().toString();

                qdrantClient.upsert(id, vector, chunk);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to ingest file", e);
        }
    }

    private List<String> chunk(String text, int maxChars) {
        List<String> chunks = new ArrayList<>();
        int start = 0;

        while (start < text.length()) {
            int end = Math.min(start + maxChars, text.length());
            chunks.add(text.substring(start, end));
            start = end;
        }
        return chunks;
    }
}
