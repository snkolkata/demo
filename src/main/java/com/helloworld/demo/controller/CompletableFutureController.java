package com.helloworld.demo.controller;


import com.helloworld.demo.service.AsyncUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletionStage;

@RestController
@RequestMapping("/api")
public class CompletableFutureController {
    @Autowired
    AsyncUserService userService;

    @GetMapping("/users/{userId}/orders/{orderId}/details")
    public CompletionStage<ResponseEntity<Map<String, String>>> getUserAndOrderDetails(
            @PathVariable String userId, @PathVariable String orderId) {
        return userService.getCombineData(userId, orderId)
                .thenApply(result -> {
                    Map<String, String> resultMap = new HashMap<>();
                    resultMap.put("data", result);
                    return ResponseEntity.ok(resultMap);
                });
    }
}
