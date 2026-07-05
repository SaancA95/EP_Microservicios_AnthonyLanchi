package com.restaurantetech.menu.service;

import com.restaurantetech.menu.exception.DishNotFoundException;
import com.restaurantetech.menu.model.Dish;
import com.restaurantetech.menu.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }


    public List<Dish> listarTodos() {
        return dishRepository.findAll();
    }


    public Dish obtenerPorId(Long id) {
        return dishRepository.findById(id)
                .orElseThrow(() -> new DishNotFoundException(id));
    }

    public Dish crear(Dish dish) {
        if (dish.getAvailable() == null) {
            dish.setAvailable(true);
        }
        return dishRepository.save(dish);
    }

    public Dish actualizar(Long id, Dish datos) {
        Dish existente = obtenerPorId(id);
        existente.setName(datos.getName());
        existente.setDescription(datos.getDescription());
        existente.setCategory(datos.getCategory());
        existente.setPrice(datos.getPrice());
        if (datos.getAvailable() != null) {
            existente.setAvailable(datos.getAvailable());
        }
        return dishRepository.save(existente);
    }

    public void eliminar(Long id) {
        Dish existente = obtenerPorId(id);
        dishRepository.delete(existente);
    }
}
