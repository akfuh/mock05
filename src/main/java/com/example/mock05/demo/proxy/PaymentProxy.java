package com.example.mock05.demo.proxy;

import com.example.mock05.demo.service.PaymentService;

public class PaymentProxy  implements PaymentService {
    private PaymentService target;
    public PaymentProxy (PaymentService target){
        this.target = target;
    }

    @Override
    public void pay(){
        System.out.println("Before payment..");
        target.pay();
        System.out.println("After payment.");
    }
}
