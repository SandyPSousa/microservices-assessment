package com.example.serviceb.client;

import com.example.serviceb.dto.ItemDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ServiceAClientTest {

    @Test
    void testGetItem() {
        WebClient.Builder builder = mock(WebClient.Builder.class);
        WebClient webClient = mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);

        when(builder.baseUrl(anyString())).thenReturn(builder);
        when(builder.build()).thenReturn(webClient);

        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString(), any(Long.class))).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);

        ItemDto mockDto = new ItemDto();
        mockDto.setId(1L);
        mockDto.setName("Mock Item");
        when(responseSpec.bodyToMono(ItemDto.class)).thenReturn(Mono.just(mockDto));

        ServiceAClient client = new ServiceAClient(builder);

        Mono<ItemDto> resultMono = client.getItem(1L);
        ItemDto result = resultMono.block();

        Assertions.assertNotNull(result);
        Assertions.assertEquals("Mock Item", result.getName());
    }
}