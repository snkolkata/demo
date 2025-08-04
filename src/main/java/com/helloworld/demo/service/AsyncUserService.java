package com.helloworld.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;

@Service
public class AsyncUserService {

    @Autowired
    ExternalServiceMock externalServiceMock;

    public CompletableFuture<String> getUserAsync(String userid){
        return CompletableFuture.supplyAsync(()->externalServiceMock.getUserId(userid));
    }
    public CompletableFuture<String> gerOrderAsync(String orderId){

       return CompletableFuture.supplyAsync(()->externalServiceMock.getOrderId(orderId));
    }

    public CompletableFuture<String> getCombineData(String userId, String orderId) {
        Instant start = Instant.now();

        return getUserAsync(userId)
                .thenCombine(gerOrderAsync(orderId), (user, order) -> user + "+" + order)
                .whenComplete((result, ex) -> {
                    Instant end = Instant.now();
                    long timeTakenMillis = Duration.between(start, end).toMillis();
                    System.out.println("getCombineData took " + timeTakenMillis + " ms");

                    if (ex != null) {
                        System.err.println("Exception occurred: " + ex.getMessage());
                    }
                });
    }

}
