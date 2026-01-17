package org.codewithanis.ecommerce.repository;

import org.codewithanis.ecommerce.model.Cart;
import org.codewithanis.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart findByUserId(Long userId);
    // Cart findByUserId(Long userId);

}
