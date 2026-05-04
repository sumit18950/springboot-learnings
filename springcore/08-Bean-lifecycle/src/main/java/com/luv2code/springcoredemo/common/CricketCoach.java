package com.luv2code.springcoredemo.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component

public class CricketCoach implements Coach {

    public CricketCoach(){
        System.out.println("In constructor: "+ getClass().getSimpleName());
    }

//    define our init method
    @PostConstruct   //Runs after the bean has been created and dependencies injected.
    public void doMyStartupstuff(){
        System.out.println("In doMyStartupStuff(): "+ getClass().getSimpleName());
    }
    
// define our destroy method
    @PreDestroy   // Runs just before the bean is destroyed (when the application context is shutting down).
    public void doMyCleanupstuff(){
        System.out.println("In doMyCleanupStuff(): "+ getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Practise fast bowling for 15 mintues..";
    }
}


//@PostConstruct and @PreDestroy, are part of the bean lifecycle management in Spring.
