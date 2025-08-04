package com.helloworld.demo.service;


import org.springframework.stereotype.Service;

@Service
public class ExternalServiceMock {


    public String getUserId(String userId){

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return userId;
    }

    public String getOrderId(String orderId){

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return orderId;
    }

}
