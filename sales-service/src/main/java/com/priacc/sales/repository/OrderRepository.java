
package com.priacc.sales.repository;

import com.priacc.sales.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
