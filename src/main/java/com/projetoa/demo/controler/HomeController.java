package com.projetoa.demo.controler;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projetoa.demo.service.HomeService;

@RestController
public class HomeController {
    private final HomeService service;

    public HomeController(HomeService service) {
        this.service = service;
    }

    @GetMapping
    public String home(@RequestParam(defaultValue = "World") String name) {
        return service.getMessage(name);
    }
}
