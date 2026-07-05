package com.restaurantetech.inventory.exception;


public class InventoryNotFoundException extends RuntimeException {

    public InventoryNotFoundException(Long dishId) {
        super("No existe registro de inventario para el plato con id " + dishId + ".");
    }
}
