package com.example.FirstApi.Service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String greeting() {
        return "Hello Springboot";
    }

    public String aboutMe() {
        return "About of Springboot";
    }

    public String lecture() {
        return "Lecture of SpringBoot";
    }
}