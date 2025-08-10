package com.restspringapp.rest_spring_boot_api.controller;

import com.restspringapp.rest_spring_boot_api.service.ExternalApiService;
import com.restspringapp.rest_spring_boot_api.service.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class RestSpringBootAPIController {
    private final ExternalApiService externalApiService;
    @GetMapping("/hello")
    public String hello(){
        return "Hello World";
    }

    @Autowired
    public RestSpringBootAPIController(ExternalApiService externalApiService) {
        this.externalApiService = externalApiService;
    }

    @GetMapping("/fetchData")
    public Mono<String> getData() {
        return externalApiService.fetchDataFromExternalApi();
    }
}
