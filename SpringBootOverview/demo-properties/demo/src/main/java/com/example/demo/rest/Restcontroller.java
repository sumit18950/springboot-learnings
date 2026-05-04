package com.example.demo.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Restcontroller {

//    inject properties for: coach.name and team.name
        @Value("${coach.name}")
        private String coachName;

        @Value("${team.name}")
        private String teamName;

        @GetMapping("/teaminfo")
        public String teaminfo(){
            return "Coach:" + coachName + ", teamName:" + teamName;
        }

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
