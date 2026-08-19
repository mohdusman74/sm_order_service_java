package com.sm_order_service_java.service;

import com.sm_order_service_java.commonUtil.CommonUtils;
import com.sm_order_service_java.commonUtil.ResponseDto;
import com.sm_order_service_java.dto.OrderDto;
import com.sm_order_service_java.entity.OrderEntity;
import com.sm_order_service_java.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    private OrderRepository orderRepository;
    private CommonUtils commonUtils;

    OrderServiceImpl(OrderRepository orderRepository, CommonUtils commonUtils) {
        this.orderRepository = orderRepository;
        this.commonUtils = commonUtils;
    }

    @Override
    public ResponseEntity<ResponseDto> saveOrder(OrderDto orderDto) {
        OrderEntity  orderEntity = new OrderEntity();
        orderEntity.setProduct(orderDto.getProduct());
        orderEntity.setProductName(orderDto.getProductName());
        orderEntity.setProductDesc(orderDto.getProductDesc());
        orderEntity.setProductPrice(orderDto.getProductPrice());
        orderEntity.setProductImg(orderDto.getProductImg());
        orderEntity = orderRepository.save(orderEntity);
        ResponseDto responseDto = commonUtils.responseData("200", "Order saved successfully", orderEntity);
        return ResponseEntity.ok(responseDto);
    }
}
