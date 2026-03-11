package com.example.demo.services;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class QuatesServiceImp implements QuateService{

    @Override
    @Cacheable("quates")
    public String getRandomeQuates() {
        simulateSlowService();
        return UUID.randomUUID().toString();
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
