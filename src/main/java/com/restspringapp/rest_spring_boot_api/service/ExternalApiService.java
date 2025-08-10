package com.restspringapp.rest_spring_boot_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ExternalApiService {

    private final WebClient webClient;

    public ExternalApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> fetchDataFromExternalApi() {
        return webClient.get()
                .uri("/objects") // Relative URI if base URL is configured, or full URI
                .retrieve()
                .bodyToMono(String.class); // Map response to a POJO
    }

    /*public Mono<String> postDataToExternalApi(YourRequestObject requestBody) {
        return webClient.post()
                .uri("/data/submit")
                .bodyValue(requestBody) // Send request body
                .retrieve()
                .bodyToMono(String.class); // Or map to a response POJO
    }*/
}