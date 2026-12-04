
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
        return repository.save(orders);
    }

    public Orders update(Integer id, Orders updated) {
        Orders existing = getById(id);

        existing.setUserId(updated.getUserId());
        existing.setAddressId(updated.getAddressId());
        existing.setPaymentId(updated.getPaymentId());
        existing.setOrderDate(updated.getOrderDate());
        existing.setStatus(updated.getStatus());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        Orders existing = getById(id);
        repository.delete(existing);
    }
}
