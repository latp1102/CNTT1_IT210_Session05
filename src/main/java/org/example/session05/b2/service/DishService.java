package org.example.session05.b2.service;

import org.example.session05.b2.restaurant.Dish;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getAllDishes() {
        return List.of(
                new Dish(1L, "Phở", 450000, true),
                new Dish(2L, "Bún", 400000, true),
                new Dish(3L, "Cơm", 350000, false),
                new Dish(4L, "Cháo", 250000, true)
        );
    }
}
