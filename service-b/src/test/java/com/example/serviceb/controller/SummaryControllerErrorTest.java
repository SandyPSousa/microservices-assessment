package com.example.serviceb.controller;

import com.example.serviceb.client.ServiceAClient;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class SummaryControllerErrorTest {
    @Test
    void summaryReturnsNotFoundWhenClientErrors() {
        ServiceAClient client = Mockito.mock(ServiceAClient.class);
        Mockito.when(client.getItem(1L)).thenReturn(Mono.error(new RuntimeException("fail")));
        SummaryController controller = new SummaryController(client);
        Mono<ResponseEntity<String>> resMono = controller.summary(1L);
        ResponseEntity<String> res = resMono.block();
        assertEquals(404, res.getStatusCodeValue());
    }
}
