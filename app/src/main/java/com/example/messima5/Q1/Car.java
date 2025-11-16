package com.example.messima5.Q1;

public class Car extends Vehicle {

    @Override
    public void start() {
        System.out.println("Car is  starting ");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopping");
    }

    @Override
    public void accelerate() {
        System.out.println("Car is accelerating");
    }
}
