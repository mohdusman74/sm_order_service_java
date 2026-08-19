package com.sm_order_service_java.commonUtil;

import org.springframework.stereotype.Component;

@Component
public class CommonUtils {


    public ResponseDto responseData(String code,String msg,Object data){
        ResponseDto responseDto = new ResponseDto();
        responseDto.setData(data);
        responseDto.setStatus_code(code);
        responseDto.setStatus_message(msg);
        return  responseDto;
    }
}
