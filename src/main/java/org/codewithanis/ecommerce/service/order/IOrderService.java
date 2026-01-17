package org.codewithanis.ecommerce.service.order;

import java.util.List;

import org.codewithanis.ecommerce.dto.OrderDto;
import org.codewithanis.ecommerce.model.Order;

public interface IOrderService {
    Order placeOrder(Long userId);

    OrderDto getOrder(Long orderId);

    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
