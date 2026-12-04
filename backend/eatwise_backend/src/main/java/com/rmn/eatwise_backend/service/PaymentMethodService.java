
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.PaymentMethod;
import com.rmn.eatwise_backend.repository.PaymentMethodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentMethodService {

    private final PaymentMethodRepository repository;

    public PaymentMethodService(PaymentMethodRepository repository) {
        this.repository = repository;
    }

    public List<PaymentMethod> getAll() {
        return repository.findAll();
    }

    public PaymentMethod getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment Method not found"));
    }

    public PaymentMethod create(PaymentMethod paymentMethod) {
        return repository.save(paymentMethod);
    }

    public PaymentMethod update(Integer id, PaymentMethod updated) {
        PaymentMethod existing = getById(id);
        existing.setPaymentMethod(updated.getPaymentMethod());
        return repository.save(existing);
    }

    public void delete(Integer id) {
        PaymentMethod existing = getById(id);
        repository.delete(existing);
    }
}
