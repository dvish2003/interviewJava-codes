package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

@Component
public class MyBean implements InitializingBean, DisposableBean {

    public MyBean() {
        System.out.println("1. Constructor: Bean Created");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("2. @PostConstruct: Before Initialization");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("3. afterPropertiesSet(): InitializingBean");
    }

    public void customInit() {
        System.out.println("4. Custom Init Method");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("5. @PreDestroy: Before Destroy");
    }

    @Override
    public void destroy() {
        System.out.println("6. destroy(): DisposableBean");
    }
}