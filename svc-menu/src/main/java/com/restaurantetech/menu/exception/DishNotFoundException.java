package com.restaurantetech.menu.exception;


public class DishNotFoundException extends RuntimeException {

    public DishNotFoundException(Long id) {
        super("El plato con id " + id + " no existe en el menu.");
    }
}
