package org.codewithanis.ecommerce.repository;

import java.util.List;

import org.codewithanis.ecommerce.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

}
