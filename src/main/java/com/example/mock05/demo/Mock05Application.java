package com.example.mock05.demo;

import com.example.mock05.demo.impl.AliPayService;
import com.example.mock05.demo.impl.WechatPayService;
import com.example.mock05.demo.proxy.CglibProxyFactory;
import com.example.mock05.demo.proxy.PaymentInvocationHandler;
import com.example.mock05.demo.proxy.PaymentProxy;
import com.example.mock05.demo.service.PaymentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.Proxy;

@SpringBootApplication
public class Mock05Application  {

    public static void main(String[] args)throws Exception {
//        SpringApplication.run(Mock05Application.class, args);
//        static proxy
//        PaymentService service = new PaymentProxy(new AliPayService());
//        service.pay();


//        dynamic proxy. JDK dynamic proxy.
//        PaymentService target = new AliPayService();
//        PaymentService proxy = (PaymentService) Proxy.newProxyInstance(
//                target.getClass().getClassLoader(), target.getClass().getInterfaces(),
//                new PaymentInvocationHandler(target)
//        );
//        proxy.pay();


//        CGlib proxy.
//        WechatPayService target = new WechatPayService();
//        WechatPayService proxy = (WechatPayService) new CglibProxyFactory(target).createProxy();
//        proxy.pay();

//autowired & resource  & component scan
//        ApplicationContext context = SpringApplication.run(Mock05Application.class, args);
//        TestController controller = context.getBean(TestController.class);
//        controller.test();

//        transactional. AOP.
        ApplicationContext context = SpringApplication.run(Mock05Application.class, args);
        TestRunner runner = context.getBean(TestRunner.class);
        runner.run();

    }

}
