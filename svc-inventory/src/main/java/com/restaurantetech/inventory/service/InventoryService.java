package com.restaurantetech.inventory.service;

import com.restaurantetech.inventory.exception.InsufficientStockException;
import com.restaurantetech.inventory.exception.InventoryNotFoundException;
import com.restaurantetech.inventory.model.InventoryItem;
import com.restaurantetech.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }
    public List<InventoryItem> listarTodos() {
        return inventoryRepository.findAll();
    }


    public InventoryItem obtenerPorDishId(Long dishId) {
        return inventoryRepository.findByDishId(dishId)
                .orElseThrow(() -> new InventoryNotFoundException(dishId));
    }

    public InventoryItem crear(InventoryItem item) {
        return inventoryRepository.save(item);
    }


    public InventoryItem decrementar(Long dishId, Integer cantidad) {
        InventoryItem item = obtenerPorDishId(dishId);

        if (item.getStockQuantity() < cantidad) {
            throw new InsufficientStockException(
                    "Stock insuficiente para el plato con id " + dishId +
                    ". Disponible: " + item.getStockQuantity() +
                    ", solicitado: " + cantidad + ".");
        }

        item.setStockQuantity(item.getStockQuantity() - cantidad);
        return inventoryRepository.save(item);
    }
}
