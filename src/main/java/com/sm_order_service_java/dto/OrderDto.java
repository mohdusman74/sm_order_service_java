package com.sm_order_service_java.dto;

import lombok.Data;

@Data
public class OrderDto {

    private String product;
    private String productName;
    private String productDesc;
    private String productPrice;
    private String productImg;
}
