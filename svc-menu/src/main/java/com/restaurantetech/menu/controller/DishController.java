package com.restaurantetech.menu.controller;

import com.restaurantetech.menu.model.Dish;
import com.restaurantetech.menu.service.DishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/menu/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }


    @PostMapping
    public ResponseEntity<Dish> crear(@Valid @RequestBody Dish dish) {
        Dish creado = dishService.crear(dish);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }


    @GetMapping
    public ResponseEntity<List<Dish>> listar() {
        return ResponseEntity.ok(dishService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dish> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(dishService.obtenerPorId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Dish> actualizar(@PathVariable Long id, @Valid @RequestBody Dish dish) {
        return ResponseEntity.ok(dishService.actualizar(id, dish));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        dishService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
