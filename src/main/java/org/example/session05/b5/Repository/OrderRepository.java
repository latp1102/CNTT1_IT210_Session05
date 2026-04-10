package org.example.session05.b5.Repository;

import org.example.session05.b5.model.Order;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final Map<Long, Order> data = new HashMap<>();
    private long nextId = 1;
    public Order save(Order order) {
        order.setId(nextId++);
        data.put(order.getId(), order);
        return order;
    }
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }
}
