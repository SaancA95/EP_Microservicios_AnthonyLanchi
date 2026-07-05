package com.restaurantetech.orders.client;

import com.restaurantetech.orders.dto.DishResponse;
import com.restaurantetech.orders.exception.DishNotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Component
public class MenuServiceClient {

    private final WebClient menuWebClient;

    public MenuServiceClient(@Qualifier("menuWebClient") WebClient menuWebClient) {
        this.menuWebClient = menuWebClient;
    }

    public DishResponse obtenerPlato(Long dishId) {
        return menuWebClient.get()
                .uri("/api/menu/dishes/{id}", dishId)
                .retrieve()
                // Si svc-menu devuelve 4xx (por ejemplo 404), se traduce a nuestra excepcion de negocio
                .onStatus(HttpStatusCode::is4xxClientError,
                        respuesta -> Mono.error(new DishNotFoundException(dishId)))
                .bodyToMono(DishResponse.class)
                .block();
    }
}
