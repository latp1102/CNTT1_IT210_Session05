package org.example.session05.b5.service;

import org.example.session05.b5.Repository.OrderRepository;
import org.example.session05.b5.model.Order;
import org.example.session05.b5.model.OrderItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;
    public OrderService(OrderRepository repository){
        this.repository = repository;
    }
    public Order createOrder(List<OrderItem> items){
        Order order = new Order();
        order.setItems(items);
        double total = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
        order.setTotalAmount(total);
        return repository.save(order);
    }
    public Order getOrder(Long id){
        return repository.findById(id).orElseThrow(() ->
                new RuntimeException("ko tìm thấy đơn"));
    }
}
