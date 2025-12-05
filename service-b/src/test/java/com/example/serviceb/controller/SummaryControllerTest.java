package com.example.serviceb.controller;

import com.example.serviceb.client.ServiceAClient;
import com.example.serviceb.dto.ItemDto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class SummaryControllerTest {
    @Test
    void summaryReturnsTextWhenItemPresent() {
        ServiceAClient client = Mockito.mock(ServiceAClient.class);
        ItemDto dto = new ItemDto();
        dto.setId(1L);
        dto.setName("X");
        dto.setDescription("Y");
        Mockito.when(client.getItem(1L)).thenReturn(Mono.just(dto));
        SummaryController controller = new SummaryController(client);
        Mono<ResponseEntity<String>> resMono = controller.summary(1L);
        ResponseEntity<String> res = resMono.block();
        assertEquals(200, res.getStatusCodeValue());
        assertTrue(res.getBody().contains("X"));
    }
}
