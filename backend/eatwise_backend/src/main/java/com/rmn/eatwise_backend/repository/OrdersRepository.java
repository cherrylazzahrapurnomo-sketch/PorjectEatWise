
package com.rmn.eatwise_backend.repository;

import com.rmn.eatwise_backend.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}
