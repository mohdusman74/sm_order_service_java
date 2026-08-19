package com.sm_order_service_java.controller;

import com.sm_order_service_java.commonUtil.ResponseDto;
import com.sm_order_service_java.dto.OrderDto;
import com.sm_order_service_java.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/save-order")
    public ResponseEntity<ResponseDto> saveOrder(@RequestBody OrderDto orderDto) {
        ResponseEntity<ResponseDto> response = orderService.saveOrder(orderDto);
        return response;
    }

}
