package com.example.FirstApi.Controller;

import com.example.FirstApi.Service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Autowired
    HelloService s;
    @GetMapping("/")
    public String greet(){
        return s.greeting();
    }
    @GetMapping("/about")
    public String aboutUs(){
        return s.aboutMe();
    }
    @GetMapping("/about/lecture")
    public  String lec(){
        return s.lecture();
    }
}