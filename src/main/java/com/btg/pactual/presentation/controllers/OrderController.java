package com.btg.pactual.presentation.controllers;

import com.btg.pactual.application.dtos.ApiResponse;
import com.btg.pactual.application.dtos.OrderResponse;
import com.btg.pactual.application.dtos.PaginationResponse;
import com.btg.pactual.application.services.OrderService;
import com.btg.pactual.domain.models.pagination.PageRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/customers/{customerId}/orders")
    public ResponseEntity<ApiResponse<OrderResponse>> listOrders(
            @PathVariable Long customerId,
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size) {

        Page<OrderResponse> result = orderService.findAllByCustomerId(
                customerId, new PageRequest(page, size)
        );
        var totalOnOrders = orderService.findTotalByCustomerId(customerId);

        return ResponseEntity.ok(new ApiResponse<>(
                Map.of("totalOnOrders", totalOnOrders),
                result.getContent(),
                PaginationResponse.from(result)
        ));
    }

}
