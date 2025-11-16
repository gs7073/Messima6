package com.example.messima5.Q1;

public class Motorcycle extends Vehicle {

    @Override
    public void start() {
        System.out.println("Motorcycle is starting");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle is stopping");
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle is accelerating");
    }
}
