
package com.rmn.eatwise_backend.repository;

import com.rmn.eatwise_backend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

}
