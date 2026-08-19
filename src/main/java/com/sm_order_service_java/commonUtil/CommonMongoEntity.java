package com.sm_order_service_java.commonUtil;

import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;

public class CommonMongoEntity {

    @Field("created_date")
    protected String createdDate = new Date().toString();

    @Field("updated_date")
    protected String updatedDate = new Date().toString();
}