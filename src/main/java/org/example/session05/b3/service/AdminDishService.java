package org.example.session05.b3.service;

import org.example.session05.b3.restaurant.AdminDish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {
    private List<AdminDish> dishs = new ArrayList<>();
    public AdminDishService() {
        dishs.add(new AdminDish(1L,"Phở",45000));
        dishs.add(new AdminDish(2L,"Bún",40000));
        dishs.add(new AdminDish(3L,"Cơm",35000));
        dishs.add(new AdminDish(4L,"Cháo",25000));
    }
    public List<AdminDish> findAll() {
        return dishs;
    }
    public AdminDish findById(Long id) {
        return dishs.stream().filter(dish -> dish.getId().equals(id)).findFirst().orElse(null);
    }
    public void updateDish(AdminDish updateDish) {
        AdminDish existingDish = findById(updateDish.getId());
        if (existingDish != null) {
            existingDish.setName(updateDish.getName());
            existingDish.setPrice(updateDish.getPrice());
        }
    }
}
