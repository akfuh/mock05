package com.example.mock05.demo;

import com.example.mock05.demo.service.PaymentService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestController {
//    @Autowired
//    private PaymentService paymentService;
    @Resource
    private PaymentService paymentService;

    public void test(){
        paymentService.pay();
    }
}
