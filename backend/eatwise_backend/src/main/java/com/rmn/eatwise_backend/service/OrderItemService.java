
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
        validateOrderItem(orderItem);
        return repository.save(orderItem);
    }

    public OrderItem update(Integer id, OrderItem updated) {
        OrderItem existing = getById(id);

        validateOrderItem(updated);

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

    private void validateOrderItem(OrderItem orderItem) {
        if (orderItem == null ||
                orderItem.getOrderId() == null ||
                orderItem.getFoodId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order ID and Food ID are required");
        }

        if (orderItem.getQuantity() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero");
        }

        if (orderItem.getUnitPrice() == null ||
                orderItem.getUnitPrice().signum() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unit price cannot be negative or empty");
        }
    }
}
