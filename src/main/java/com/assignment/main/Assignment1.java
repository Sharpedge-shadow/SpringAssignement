package com.assignment.main;

import com.assignment.beans.Person;

import com.assignment.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class Assignment1 {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        String[] persons = context.getBeanNamesForType(Person.class);
        Person person = context.getBean(Person.class);
     //   String[] names = context.getBeanNamesForType(Vehicle.class);
//        Vehicle vehicle = context.getBean(Vehicle.class);
//        vehicle.getVehicleServices().moveVehicle();
//        vehicle.getVehicleServices().playMusic();
        System.out.println(Arrays.toString(persons));
        System.out.println(person.getName());
        System.out.println(person.getVehicle());
        person.getVehicle().getVehicleServices().playMusic();
        person.getVehicle().getVehicleServices().moveVehicle();

    }
}
