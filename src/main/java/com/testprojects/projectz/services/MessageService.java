package com.testprojects.projectz.services;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Service;

@Service
public class MessageService {
     /**
     * @return
     */
    public String getGreetingMessage() {
        return "Greetings from MessageService!";
    }

    public String getRandomNumber() {
        return String.valueOf((int) (Math.random() * 10000));
    }
    public String getRandomNumberMessage() {
        return "Your random number is: " + getRandomNumber();
    }

    public  String generate256BitKey() {
        byte[] key = new byte[32]; // 256 bits = 32 bytes
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(key);
        return Base64.getEncoder().encodeToString(key);
    }


}
