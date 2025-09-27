package com.testprojects.projectz.controllers;
import com.testprojects.projectz.services.MessageService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/message")
    public String randomNumber()
    {
        return messageService.getRandomNumberMessage();

    }
    @GetMapping("/greet")   
    public String greeting()
    {
        return messageService.getGreetingMessage();
    }

    @GetMapping("/random")  
    public String randomNum()
    {
        return messageService.getRandomNumber();
    }
    // Endpoint to generate and return a 256-bit key
    @GetMapping("/generateKey")
    public  String generateKey() {
        String key = messageService.generate256BitKey();
        return "Your generated 256bit key is: " + key;

    }
}
