package com.example.serviceb.controller;

import com.example.serviceb.client.ServiceAClient;
import com.example.serviceb.dto.ItemDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {
    private final ServiceAClient client;

    public SummaryController(ServiceAClient client) {
        this.client = client;
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<String>> summary(@PathVariable Long id) {
        return client.getItem(id)
                .map(item -> ResponseEntity.ok("Item: " + item.getName() + " - " + item.getDescription()))
                .onErrorReturn(ResponseEntity.notFound().build());
    }
}
