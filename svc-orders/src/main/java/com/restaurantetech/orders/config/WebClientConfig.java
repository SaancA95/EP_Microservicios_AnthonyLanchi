package com.restaurantetech.orders.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class WebClientConfig {

    @Value("${services.menu.url}")
    private String menuServiceUrl;

    @Value("${services.inventory.url}")
    private String inventoryServiceUrl;


    @Bean
    public WebClient menuWebClient(WebClient.Builder builder) {
        return builder.baseUrl(menuServiceUrl).build();
    }

    @Bean
    public WebClient inventoryWebClient(WebClient.Builder builder) {
        return builder.baseUrl(inventoryServiceUrl).build();
    }
}
