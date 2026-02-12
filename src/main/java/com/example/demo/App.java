package com.example.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {

    @SuppressWarnings("resource")
	public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Constructor Injection
        Car car = (Car) context.getBean("car");
        car.drive();

        System.out.println("------------");

        // Setter Injection
        Bike bike = (Bike) context.getBean("bike");
        bike.ride();
    }
}