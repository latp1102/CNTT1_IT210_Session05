package org.example.session05.b3.controller;

import org.example.session05.b3.restaurant.AdminDish;
import org.example.session05.b3.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/b3")
public class AdminDishController {
    private final AdminDishService dishServices;
    public AdminDishController(AdminDishService dishServices) {
        this.dishServices = dishServices;
    }
    @GetMapping("/dishes")
    public String showDishList(Model model) {
        model.addAttribute("dishes", dishServices.findAll());
        return "b3/dish-list";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        AdminDish dishs = dishServices.findById(id);
        if(dishs==null){
            model.addAttribute("err", "ko tìm thấy món ăn");
            return "redirect:/b3/dishes";
        }
        model.addAttribute("dish", dishs);
        return "b3/edit-dish";
    }
    @PostMapping("/edit/{id}")
    public String updateDish(@PathVariable("id") Long id, @ModelAttribute("dish") AdminDish dishs) {
        AdminDish dishss = dishServices.findById(id);
        if(dishss==null){
            return "redirect:/b3/dishes";
        }
        dishss.setName(dishs.getName());
        dishss.setPrice(dishs.getPrice());
        dishServices.updateDish(dishss);
        return "redirect:/b3/dishes";
    }
}

