package com.trainibit.orders.orders_ms.repository;

import com.trainibit.orders.orders_ms.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDetailsRepository extends JpaRepository<OrderDetail, Long> {
    Long id(Long id);
}
