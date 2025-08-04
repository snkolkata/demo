package com.helloworld.demo.controller;


import com.helloworld.demo.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/postmessage")
public class MessageController {
     @Autowired
    KafkaProducerService kafkaProducerService;
     @PostMapping
    public ResponseEntity<String>  sendMessage(@RequestBody String message){

        kafkaProducerService.sendMessage(message);
        return ResponseEntity.ok("message send to kafka"+message);
    }
}
