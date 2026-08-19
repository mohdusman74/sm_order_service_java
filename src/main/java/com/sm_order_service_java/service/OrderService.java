package com.sm_order_service_java.service;


import com.sm_order_service_java.commonUtil.ResponseDto;
import com.sm_order_service_java.dto.OrderDto;
import org.springframework.http.ResponseEntity;

public interface OrderService {
    ResponseEntity<ResponseDto> saveOrder(OrderDto orderDto);
}
