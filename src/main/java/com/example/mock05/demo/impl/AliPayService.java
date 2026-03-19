package com.example.mock05.demo.impl;

import com.example.mock05.demo.service.PaymentService;
import org.springframework.stereotype.Service;
// `Service` annotation. this is for autowired demo.
@Service
public class AliPayService implements PaymentService {
    @Override
    public void pay(){
        System.out.println("AliPay payment..");
    }
}
