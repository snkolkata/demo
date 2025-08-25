package com.helloworld.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;

@Service
public class AsyncUserService {

    private static final Logger logger = LoggerFactory.getLogger(AsyncUserService.class);

    @Autowired
    ExternalServiceMock externalServiceMock;

    public CompletableFuture<String> getUserAsync(String userid){
        return CompletableFuture.supplyAsync(()->externalServiceMock.getUserId(userid));
    }
    public CompletableFuture<String> getOrderAsync(String orderId){

       return CompletableFuture.supplyAsync(()->externalServiceMock.getOrderId(orderId));
    }

    public CompletableFuture<String> getCombineData(String userId, String orderId) {
        Instant start = Instant.now();

        return getUserAsync(userId)
                .thenCombine(getOrderAsync(orderId), (user, order) -> user + "+" + order)
                .whenComplete((result, ex) -> {
                    Instant end = Instant.now();
                    long timeTakenMillis = Duration.between(start, end).toMillis();
                    logger.info("getCombineData took " + timeTakenMillis + " ms");

                    if (ex != null) {
                        logger.error("Exception occurred: " + ex.getMessage());
                    }
                });
    }

}
