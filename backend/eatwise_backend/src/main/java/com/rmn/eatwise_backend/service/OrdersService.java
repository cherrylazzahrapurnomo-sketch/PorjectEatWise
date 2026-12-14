
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.Orders;
import com.rmn.eatwise_backend.repository.OrdersRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OrdersService {

    private final OrdersRepository repository;

    public OrdersService(OrdersRepository repository) {
        this.repository = repository;
    }

    public List<Orders> getAll() {
        return repository.findAll();
    }

    public Orders getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));
    }

    public Orders create(Orders orders) {
        validateOrder(orders);
        return repository.save(orders);
    }

    public Orders update(Integer id, Orders updated) {
        Orders existing = getById(id);

        validateOrder(updated);

        existing.setUserId(updated.getUserId());
        existing.setAddressId(updated.getAddressId());
        existing.setPaymentId(updated.getPaymentId());
        existing.setStatus(updated.getStatus().trim());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        Orders existing = getById(id);
        repository.delete(existing);
    }

    private void validateOrder(Orders orders) {
        if (orders == null ||
                orders.getUserId() == null ||
                orders.getAddressId() == null ||
                orders.getPaymentId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User ID, Address ID, and Payment ID are required");
        }

        if (orders.getStatus() == null ||
                orders.getStatus().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Order status cannot be empty");
        }

        if (orders.getStatus().trim().length() > 30) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order status maximum length is 30 characters");
        }
    }
}
