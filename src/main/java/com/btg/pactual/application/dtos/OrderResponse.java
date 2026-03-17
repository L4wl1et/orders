package com.btg.pactual.application.dtos;

import com.btg.pactual.domain.models.Order;
import com.btg.pactual.domain.models.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public record OrderResponse(
        Long orderId,
        Long customerId,
        BigDecimal total,
        List<OrderItem> orderItems
) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getOrderId(),
                order.getCustomerId(),
                order.getTotal(),
                order.getOrderItems()
        );
    }
}
