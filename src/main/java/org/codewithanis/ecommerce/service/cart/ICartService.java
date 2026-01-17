package org.codewithanis.ecommerce.service.cart;

import org.codewithanis.ecommerce.model.Cart;
import org.codewithanis.ecommerce.model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);

    void clearCart(Long id);

    Cart initializeNewCart(User user);

    BigDecimal getTotalPrice(Long id);

    Cart getCartByUserId(Long userId);

}
