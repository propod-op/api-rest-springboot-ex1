package fr.studi.app_springboot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController { 
    @GetMapping("/api")
    public String getHelloWorld() {
        return "Hello World";
    }

}