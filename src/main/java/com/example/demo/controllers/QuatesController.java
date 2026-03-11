package com.example.demo.controllers;

import com.example.demo.services.QuateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuatesController {

    @Autowired
    private QuateService service;

    @GetMapping("/getQuates")
    public String generateQuate(){
        return service.getRandomeQuates();
    }
}
