package com.bot.bot.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpHeaders;;
import java.util.List;
import java.util.Map;

@Service
public class GeminiClient {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.base.url}")
    private String baseUrl;

    private final RestTemplate rest = new RestTemplate();

    public List<Double> embed(String text) {

        String url = baseUrl + "/models/gemini-embedding-001:embedContent";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-goog-api-key", apiKey);

        Map<String, Object> body = Map.of(
                "model", "models/gemini-embedding-001",
                "content", Map.of(
                        "parts", List.of(
                                Map.of("text", text)
                        )
                )
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        Map<?, ?> res = rest.postForObject(url, entity, Map.class);

        List<?> values = (List<?>) ((Map<?, ?>) res.get("embedding")).get("values");
        return values.stream().map(v -> ((Number) v).doubleValue()).toList();
    }
    public String chat(String prompt) {

        String url = baseUrl + "/models/gemini-2.5-flash:generateContent";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-goog-api-key", apiKey);

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(Map.of("text", prompt)))
                )
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        Map<?, ?> res = rest.postForObject(url, entity, Map.class);

        return ((Map<?, ?>)
                ((List<?>) res.get("candidates")).get(0))
                .get("content")
                .toString();
    }

}
