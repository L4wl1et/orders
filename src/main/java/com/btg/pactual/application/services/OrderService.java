package com.btg.pactual.application.services;

import com.btg.pactual.application.dtos.OrderCreatedEvent;
import com.btg.pactual.application.dtos.OrderResponse;
import com.btg.pactual.domain.models.Order;
import com.btg.pactual.domain.models.OrderItem;
import com.btg.pactual.domain.models.pagination.PageRequest;
import com.btg.pactual.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final MongoTemplate mongoTemplate;

    public void save(OrderCreatedEvent event) {
        Order order = Order.builder()
                .orderId(event.codigoPedido())
                .customerId(event.codigoCliente())
                .total(getTotal(event))
                .orderItems(getOrderItems(event))
                .build();

        orderRepository.save(order);
    }
    public Page<OrderResponse> findAllByCustomerId(Long customerId, PageRequest pageRequest) {
        return orderRepository.findAllByCustomerId(customerId, pageRequest)
                .map(OrderResponse::from);
    }

    public BigDecimal findTotalByCustomerId(Long customerId) {
        return orderRepository.findTotalByCustomerId(customerId);
    }

    private BigDecimal getTotal(OrderCreatedEvent event) {
        return event.itens().stream()
                .map(i -> i.preco().multiply(BigDecimal.valueOf(i.quantidade())))
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }

    private static List<OrderItem> getOrderItems(OrderCreatedEvent event) {
        return event.itens().stream()
                .map(i -> new OrderItem(i.produto(), i.quantidade(), i.preco())).toList();
    }
}
