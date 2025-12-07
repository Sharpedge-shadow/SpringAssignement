package com.assignment.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("com.assignment.beans")
@ComponentScan(basePackages = {"com.assignment.implementation",
        "com.assignment.services","com.assignment.beans"})
//@ComponentScan(basePackageClasses = {com.assignment.beans.Vehicle.class,
//        com.assignment.beans.Person.class})
public class ProjectConfig {
}
