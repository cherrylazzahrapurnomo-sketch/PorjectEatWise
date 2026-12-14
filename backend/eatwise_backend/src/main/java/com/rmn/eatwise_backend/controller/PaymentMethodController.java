
package com.rmn.eatwise_backend.controller;

import com.rmn.eatwise_backend.entity.PaymentMethod;
import com.rmn.eatwise_backend.service.PaymentMethodService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodController {

    private final PaymentMethodService service;

    public PaymentMethodController(PaymentMethodService service) {
        this.service = service;
    }

    @GetMapping
    public List<PaymentMethod> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PaymentMethod getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public PaymentMethod create(@RequestBody PaymentMethod paymentMethod) {
        return service.create(paymentMethod);
    }

    @PutMapping("/{id}")
    public PaymentMethod update(
            @PathVariable Integer id,
            @RequestBody PaymentMethod paymentMethod) {
        return service.update(id, paymentMethod);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
