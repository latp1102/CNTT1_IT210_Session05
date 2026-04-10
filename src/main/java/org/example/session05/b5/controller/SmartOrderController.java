package org.example.session05.b5.controller;

import org.example.session05.b5.model.Order;
import org.example.session05.b5.model.OrderItem;
import org.example.session05.b5.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bai5")
public class SmartOrderController {
    private final OrderService orderService;
    public SmartOrderController(OrderService orderService){
        this.orderService = orderService;
    }
    @GetMapping("/order")
    public String orderPage(Model model){
        model.addAttribute("items", List.of());
        return "bai5/order-page";
    }
    @PostMapping("/order")
    public String placeOrder(Model model){
        List<OrderItem> items = List.of(
                new OrderItem(1L,"Phở",45000,2),
                new OrderItem(2L,"Bún",40000,1)
        );
        Order order = orderService.createOrder(items);
        return "redirect:/bai5/order/" + order.getId();
    }
    @GetMapping("/order/{id}")
    public String orderDetail(@PathVariable Long id, Model model){
        try{
            Order order = orderService.getOrder(id);
            model.addAttribute("order",order);
            return "bai5/order-detail";
        }
        catch (Exception e){
            model.addAttribute("error","Không tìm thấy đơn hàng");
            return "error/404";
        }
    }
}
