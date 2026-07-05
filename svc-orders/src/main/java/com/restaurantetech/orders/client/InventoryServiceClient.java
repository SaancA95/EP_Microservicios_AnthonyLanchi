package com.restaurantetech.orders.client;

import com.restaurantetech.orders.dto.InventoryResponse;
import com.restaurantetech.orders.exception.InsufficientStockException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.Map;


@Component
public class InventoryServiceClient {

    private final WebClient inventoryWebClient;

    public InventoryServiceClient(@Qualifier("inventoryWebClient") WebClient inventoryWebClient) {
        this.inventoryWebClient = inventoryWebClient;
    }

    public InventoryResponse obtenerInventario(Long dishId) {
        return inventoryWebClient.get()
                .uri("/api/inventory/{dishId}", dishId)
                .retrieve()
                .bodyToMono(InventoryResponse.class)
                // Si no hay registro (404), se devuelve null para que el servicio decida
                .onErrorResume(WebClientResponseException.NotFound.class, ex -> Mono.empty())
                .block();
    }

    public void decrementarStock(Long dishId, Integer cantidad) {
        inventoryWebClient.put()
                .uri("/api/inventory/{dishId}/decrement", dishId)
                .bodyValue(Map.of("quantity", cantidad))
                .retrieve()
                // Si el inventario responde 4xx (por ejemplo stock insuficiente), se propaga como error 400
                .onStatus(HttpStatusCode::is4xxClientError,
                        respuesta -> Mono.error(new InsufficientStockException(
                                "No se pudo descontar el stock del plato con id " + dishId + ".")))
                .bodyToMono(Void.class)
                .block();
    }
}
