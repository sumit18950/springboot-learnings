package com.luv2code.springcoredemo.rest;

import com.luv2code.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

//  define a private field for dependency.
    private Coach myCoach;

    public DemoController(){   //this constructor is just for out references to see whether this class bean initiated or not.
        System.out.println("In constructor: "+ getClass().getSimpleName());
    }
    @Autowired
    public DemoController(@Qualifier("tennisballCoach") Coach theCoach){
//        if we add public Democontroller(@Qualifier("tennisballCoach") Coach theCoach) then, the priority will be given to @Qualifier

        myCoach = theCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
