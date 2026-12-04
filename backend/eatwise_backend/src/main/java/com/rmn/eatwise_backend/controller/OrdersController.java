
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.Orders;
import com.rmn.eatwise_backend.service.OrdersService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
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
        Orders order = service.getById(id);

        if (order == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Order not found"
            );
        }

        return order;
    }

    @PostMapping
    public Orders create(@RequestBody Orders orders) {
        return service.create(orders);
    }

    @PutMapping("/{id}")
    public Orders update(@PathVariable Integer id, @RequestBody Orders orders) {
        return service.update(id, orders);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Order deleted successfully";
    }
}
