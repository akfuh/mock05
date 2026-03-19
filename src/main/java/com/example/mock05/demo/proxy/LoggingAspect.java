package com.example.mock05.demo.proxy;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.mock05.demo.service.OrderService.*(..))")
    public void before(){
        System.out.println("AOP: before method");
    }

}
