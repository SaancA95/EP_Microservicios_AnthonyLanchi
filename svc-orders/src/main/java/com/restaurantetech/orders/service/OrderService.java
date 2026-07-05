package com.restaurantetech.orders.service;

import com.restaurantetech.orders.client.InventoryServiceClient;
import com.restaurantetech.orders.client.MenuServiceClient;
import com.restaurantetech.orders.dto.DishResponse;
import com.restaurantetech.orders.dto.InventoryResponse;
import com.restaurantetech.orders.dto.OrderRequest;
import com.restaurantetech.orders.exception.DishNotAvailableException;
import com.restaurantetech.orders.exception.InsufficientStockException;
import com.restaurantetech.orders.exception.OrderNotFoundException;
import com.restaurantetech.orders.model.Order;
import com.restaurantetech.orders.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuServiceClient menuServiceClient;
    private final InventoryServiceClient inventoryServiceClient;

    @Value("${services.inventory.enabled:false}")
    private boolean inventarioActivo;

    public OrderService(OrderRepository orderRepository,
                        MenuServiceClient menuServiceClient,
                        InventoryServiceClient inventoryServiceClient) {
        this.orderRepository = orderRepository;
        this.menuServiceClient = menuServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
    }


    public List<Order> listarTodos() {
        return orderRepository.findAll();
    }


    public Order obtenerPorId(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }


    public Order crear(OrderRequest solicitud) {

        DishResponse plato = menuServiceClient.obtenerPlato(solicitud.getDishId());


        if (plato.getAvailable() == null || !plato.getAvailable()) {
            throw new DishNotAvailableException(plato.getName());
        }

        if (inventarioActivo) {
            validarYDescontarStock(solicitud.getDishId(), solicitud.getQuantity());
        }


        double total = plato.getPrice() * solicitud.getQuantity();

        Order pedido = new Order();
        pedido.setCustomerName(solicitud.getCustomerName());
        pedido.setDishId(solicitud.getDishId());
        pedido.setQuantity(solicitud.getQuantity());
        pedido.setTotal(total);
        pedido.setStatus("PENDING");

        return orderRepository.save(pedido);
    }


    private void validarYDescontarStock(Long dishId, Integer cantidad) {
        InventoryResponse inventario = inventoryServiceClient.obtenerInventario(dishId);

        if (inventario == null || inventario.getStockQuantity() == null) {
            throw new InsufficientStockException(
                    "No existe registro de inventario para el plato con id " + dishId + ".");
        }

        if (inventario.getStockQuantity() < cantidad) {
            throw new InsufficientStockException(
                    "Stock insuficiente para el plato con id " + dishId +
                    ". Disponible: " + inventario.getStockQuantity() +
                    ", solicitado: " + cantidad + ".");
        }

        inventoryServiceClient.decrementarStock(dishId, cantidad);
    }
}
