
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.OrderItem;
import com.rmn.eatwise_backend.repository.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository repository;

    public OrderItemService(OrderItemRepository repository) {
        this.repository = repository;
    }

    public List<OrderItem> getAll() {
        return repository.findAll();
    }

    public OrderItem getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order Item not found"));
    }

    public OrderItem create(OrderItem orderItem) {
        return repository.save(orderItem);
    }

    public OrderItem update(Integer id, OrderItem updated) {
        OrderItem existing = getById(id);

        existing.setOrderId(updated.getOrderId());
        existing.setFoodId(updated.getFoodId());
        existing.setQuantity(updated.getQuantity());
        existing.setUnitPrice(updated.getUnitPrice());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        OrderItem existing = getById(id);
        repository.delete(existing);
    }
}
