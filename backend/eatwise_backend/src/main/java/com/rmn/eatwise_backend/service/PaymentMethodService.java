
package com.rmn.eatwise_backend.service;

import com.rmn.eatwise_backend.entity.PaymentMethod;
import com.rmn.eatwise_backend.repository.PaymentMethodRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Payment Method not found"));
    }

    public PaymentMethod create(PaymentMethod paymentMethod) {
        validatePaymentMethod(paymentMethod);
        return repository.save(paymentMethod);
    }

    public PaymentMethod update(Integer id, PaymentMethod updated) {
        PaymentMethod existing = getById(id);

        validatePaymentMethod(updated);

        existing.setPaymentMethod(updated.getPaymentMethod().trim());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        PaymentMethod existing = getById(id);
        repository.delete(existing);
    }

    private void validatePaymentMethod(PaymentMethod paymentMethod) {
        if (paymentMethod == null ||
                paymentMethod.getPaymentMethod() == null ||
                paymentMethod.getPaymentMethod().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Payment Method cannot be empty");
        }

        if (paymentMethod.getPaymentMethod().trim().length() > 50) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Payment Method maximum length is 50 characters");
        }
    }
}
