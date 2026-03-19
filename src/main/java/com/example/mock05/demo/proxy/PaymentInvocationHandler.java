package com.example.mock05.demo.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class PaymentInvocationHandler  implements InvocationHandler {
    private Object target;
    public PaymentInvocationHandler(Object target){
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable{
        System.out.println("Before payment - dynamic proxy");
        Object result = method.invoke(target, args);
        System.out.println("After payment - dynamic proxy");
        return result;
    }
}
