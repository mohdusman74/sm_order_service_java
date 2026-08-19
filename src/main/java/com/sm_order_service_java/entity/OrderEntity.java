package com.sm_order_service_java.entity;

import com.sm_order_service_java.commonUtil.CommonMongoEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderEntity extends CommonMongoEntity {

    @Id
    private String ratingId = UUID.randomUUID().toString();
    private String product;
    private String productName;
    private String productDesc;
    private String productPrice;
    private String productImg;
}