package com.btg.pactual.domain.repository;

import com.btg.pactual.domain.models.Order;
import com.btg.pactual.domain.models.pagination.PageRequest;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;

public interface OrderRepository {
    Order save(Order event);
    Page<Order> findAllByCustomerId(Long customerId, PageRequest pageRequest);
    BigDecimal findTotalByCustomerId(Long customerId);
}
