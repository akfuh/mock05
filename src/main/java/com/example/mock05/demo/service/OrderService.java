package com.example.mock05.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    @Transactional
    public void createOrder(){
        System.out.println("Step1. create order.");
//        simulate failure. comment out when demo AOP
//        int x = 1 / 0 ;
        System.out.println("Step2. update inventory");
    }

}
