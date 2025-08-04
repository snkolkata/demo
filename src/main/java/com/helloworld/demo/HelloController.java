package com.helloworld.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import  com.helloworld.demo.exception.ResouceNotFoundException;

@RestController
public class HelloController {
    @GetMapping("/{id}")
    public String hello(@PathVariable int id) {
        if (id != 1) {
            throw new ResouceNotFoundException("Customer not found with ID: " + id);
        }
        return "Customer with ID: " + id;
    }
}
