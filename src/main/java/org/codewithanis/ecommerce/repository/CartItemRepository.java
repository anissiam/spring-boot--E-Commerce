package org.codewithanis.ecommerce.repository;

import org.codewithanis.ecommerce.model.Cart;
import org.codewithanis.ecommerce.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    void deleteAllByCartId(Long id);
}
