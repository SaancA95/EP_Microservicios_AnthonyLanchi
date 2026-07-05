package com.restaurantetech.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public class DecrementRequest {

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad a descontar debe ser al menos 1")
    private Integer quantity;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
