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

@RestController
@RequestMapping("/api")
public class CompetableFutureController {
    @Autowired
    AsyncUserService userService;

    @GetMapping("/user/{id}/{oderid}/details")
    public ResponseEntity<String> getCombineResult(@PathVariable String id, @PathVariable String oderid){
        try {
             String result = userService.getCombineData(id,oderid).get();
              Map<String,String> resultMap = new HashMap<String,String>();
              resultMap.put("test",result);
             return ResponseEntity.ofNullable(resultMap.toString());
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
