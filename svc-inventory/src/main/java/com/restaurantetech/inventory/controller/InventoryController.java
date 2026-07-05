package com.restaurantetech.inventory.controller;

import com.restaurantetech.inventory.dto.DecrementRequest;
import com.restaurantetech.inventory.model.InventoryItem;
import com.restaurantetech.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }


    @PostMapping
    public ResponseEntity<InventoryItem> crear(@Valid @RequestBody InventoryItem item) {
        InventoryItem creado = inventoryService.crear(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }


    @GetMapping
    public ResponseEntity<List<InventoryItem>> listar() {
        return ResponseEntity.ok(inventoryService.listarTodos());
    }

    @GetMapping("/{dishId}")
    public ResponseEntity<InventoryItem> obtener(@PathVariable Long dishId) {
        return ResponseEntity.ok(inventoryService.obtenerPorDishId(dishId));
    }

    @PutMapping("/{dishId}/decrement")
    public ResponseEntity<InventoryItem> decrementar(@PathVariable Long dishId,
                                                     @Valid @RequestBody DecrementRequest solicitud) {
        return ResponseEntity.ok(inventoryService.decrementar(dishId, solicitud.getQuantity()));
    }
}
