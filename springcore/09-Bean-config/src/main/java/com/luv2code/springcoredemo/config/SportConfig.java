package com.luv2code.springcoredemo.config;

import com.luv2code.springcoredemo.common.Coach;
import com.luv2code.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration   //Marks a class as a configuration class. Tells Spring that this class contains bean definitions.
public class SportConfig {
    @Bean("aquatic")  // custom bean id
    public Coach swimCoach(){  //here bean id is method name with letter as lowercase for Qualifier injection
        return new SwimCoach();
    }
}



// @Bean Marks a method inside a @Configuration class as a bean producer.
//The method’s return value is registered as a bean in the Spring container.