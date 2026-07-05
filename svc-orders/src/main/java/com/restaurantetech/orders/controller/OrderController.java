package com.restaurantetech.orders.controller;

import com.restaurantetech.orders.dto.OrderRequest;
import com.restaurantetech.orders.model.Order;
import com.restaurantetech.orders.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> crear(@Valid @RequestBody OrderRequest solicitud) {
        Order creado = orderService.crear(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
    @GetMapping
    public ResponseEntity<List<Order>> listar() {
        return ResponseEntity.ok(orderService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.obtenerPorId(id));
    }
}
