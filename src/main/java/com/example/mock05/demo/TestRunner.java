package com.example.mock05.demo;

import com.example.mock05.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TestRunner {
    @Autowired
    private OrderService orderService;

    public void run(){
        try{
            orderService.createOrder();
        }catch(Exception e){
            System.out.println("Transaction rolled back.");

        }
    }
}
