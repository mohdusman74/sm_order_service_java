package com.sm_order_service_java.commonUtil;

import lombok.Data;

@Data
public class ResponseDto {

    private String status_code;
    private String status_message;
    private Object data;
}
