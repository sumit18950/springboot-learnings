package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Restcontroller {

//    expose "/" that returns hello world.
    @GetMapping("/")
    public String hello(){
        return "Hello World !";
    }

    @GetMapping("/workout")
    public String workout(){
        return "Run a 5k";
    }


    @GetMapping("/fortune")
        public String dailyworkout(){
        return ("am the hero ");
        }
}
