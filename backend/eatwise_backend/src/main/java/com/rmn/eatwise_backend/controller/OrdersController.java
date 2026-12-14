
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.Orders;
import com.rmn.eatwise_backend.service.OrdersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {

    private final OrdersService service;

    public OrdersController(OrdersService service) {
        this.service = service;
    }

    @GetMapping
    public List<Orders> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Orders getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Orders create(@RequestBody Orders orders) {
        return service.create(orders);
    }

    @PutMapping("/{id}")
    public Orders update(
            @PathVariable Integer id,
            @RequestBody Orders orders) {
        return service.update(id, orders);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
