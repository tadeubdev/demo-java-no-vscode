package com.projetoa.demo.service;

import org.springframework.stereotype.Service;

@Service
public class HomeService {
    private final DateService dateService;

    public HomeService(DateService dateService) {
        this.dateService = dateService;
    }

    public String getMessage(String name) {
        String today = dateService.getTodayBrFormatted();
        return "Hello, " + name + "! Today is " + today + ".";
    }
}
