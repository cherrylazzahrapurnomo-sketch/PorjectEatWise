
package com.rmn.eatwise_backend.repository;

import com.rmn.eatwise_backend.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentMethodRepository
        extends JpaRepository<PaymentMethod, Integer> {
}
