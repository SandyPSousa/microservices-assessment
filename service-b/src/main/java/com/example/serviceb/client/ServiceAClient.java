package com.example.serviceb.client;

import com.example.serviceb.dto.ItemDto;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ServiceAClient {
    private final WebClient webClient;

    public ServiceAClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl(System.getenv().getOrDefault("SERVICE_A_URL","http://service-a:8080")).build();
    }

    public Mono<ItemDto> getItem(Long id) {
        return webClient.get().uri("/api/items/{id}", id).retrieve().bodyToMono(ItemDto.class);
    }
}
