package com.testprojects.projectz.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/")
    public String hello(){
        return "Hello world!";
    }

    @GetMapping("/greetings")
    public String greetings(@RequestParam String greet) {
        return "Welcome here I am your captain " +greet+ " today and tommorrow...";
}
}
