package com.example.legalsearch.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AiClient {

    private final WebClient webClient;

    public AiClient(@Value("${ai.service.base-url:http://localhost:8000}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public String summarize(String text) {
        var requestBody = new SummarizeRequest(text);
        var response = webClient.post()
                .uri("/summarize")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(SummarizeResponse.class)
                .block();
        return response != null ? response.summary : "";
    }

    public float[] embed(String text) {
        var requestBody = new EmbedRequest(text);
        var response = webClient.post()
                .uri("/embed")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(EmbedResponse.class)
                .block();
        if (response == null || response.embedding == null) {
            return new float[0];
        }
        float[] floats = new float[response.embedding.length];
        for (int i = 0; i < response.embedding.length; i++) {
            floats[i] = response.embedding[i].floatValue();
        }
        return floats;
    }

    private record SummarizeRequest(String text) {}
    private static class SummarizeResponse { public String summary; }

    private record EmbedRequest(String text) {}
    private static class EmbedResponse { public Double[] embedding; }

    @Override
    public String toString() {
        return "AiClient{" +
                "webClient=" + webClient +
                '}';
    }
}
