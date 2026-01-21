package com.bot.bot.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class QdrantClient {

    @Value("${qdrant.url}")
    private String qdrantUrl;

    @Value("${qdrant.collection}")
    private String collection;

    private final RestTemplate rest = new RestTemplate();

    public void upsert(String id, List<Double> vector, String text) {

        Map<String, Object> point = Map.of(
                "id", id,
                "vector", vector,
                "payload", Map.of("text", text)
        );

        rest.put(
                qdrantUrl + "/collections/" + collection + "/points?wait=true",
                Map.of("points", List.of(point))
        );
    }
    public List<Map<String, Object>> search(List<Double> vector, int limit) {

        String url = qdrantUrl + "/collections/" + collection + "/points/search";

        Map<String, Object> body = Map.of(
                "vector", vector,
                "limit", limit,
                "with_payload", true     // 🔥 THIS WAS MISSING
        );

        Map<?, ?> res = rest.postForObject(url, body, Map.class);
        return (List<Map<String, Object>>) res.get("result");
    }


}
