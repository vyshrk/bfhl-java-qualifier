package com.example.bfh.service;

import com.example.bfh.dto.GenerateWebhookRequest;
import com.example.bfh.dto.GenerateWebhookResponse;
import com.example.bfh.dto.SubmitFinalQueryRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class BfhClient {
    private static final Logger log = LoggerFactory.getLogger(BfhClient.class);

    private final WebClient webClient;

    public BfhClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public GenerateWebhookResponse generateWebhook(GenerateWebhookRequest req) {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        log.info("POST {}", url);
        return webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(req))
                .retrieve()
                .bodyToMono(GenerateWebhookResponse.class)
                .doOnNext(r -> log.info("Received webhook={}, token starts with={}", r.getWebhook(),
                        r.getAccessToken() != null
                                ? r.getAccessToken().substring(0, Math.min(10, r.getAccessToken().length()))
                                : "null"))
                .block();
    }

    public String submitFinalQuery(String webhookUrlOrNull, String accessToken, String finalQuery) {

        String url = (webhookUrlOrNull != null && !webhookUrlOrNull.isBlank())
                ? webhookUrlOrNull
                : "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

        String authHeader = accessToken == null ? "" : accessToken; // use raw JWT, no "Bearer "
        log.info("Submitting finalQuery to {}", url);
        SubmitFinalQueryRequest payload = new SubmitFinalQueryRequest(finalQuery);
        return webClient.post()
                .uri(url)
                .header(HttpHeaders.AUTHORIZATION, authHeader)
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(payload))
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(ex -> {
                    log.error("Submission failed: {}", ex.toString());
                    return Mono.just("{\"error\":\"" + ex.getMessage() + "\"}");
                })
                .block();
    }
}
