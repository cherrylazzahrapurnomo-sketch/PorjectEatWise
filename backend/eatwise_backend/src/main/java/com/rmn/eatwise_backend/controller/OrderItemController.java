
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.OrderItem;
import com.rmn.eatwise_backend.service.OrderItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService service;

    public OrderItemController(OrderItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<OrderItem> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public OrderItem getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public OrderItem create(@RequestBody OrderItem orderItem) {
        return service.create(orderItem);
    }

    @PutMapping("/{id}")
    public OrderItem update(
            @PathVariable Integer id,
            @RequestBody OrderItem orderItem) {
        return service.update(id, orderItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
