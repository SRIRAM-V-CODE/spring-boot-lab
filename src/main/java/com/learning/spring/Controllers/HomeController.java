package com.learning.spring.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public  String home(){
        return  "This is the home page of the spring app";
    }

    @GetMapping("/learnRoute")
    public  String learnRoute(){
        return  "This is the learnRoute page of the spring app";
    }
}
