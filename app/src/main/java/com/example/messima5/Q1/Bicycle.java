package com.example.messima5.Q1;

public class Bicycle extends Vehicle {

    @Override
    public void start() {
        System.out.println("Bicycle is starting to move");
    }

    @Override
    public void stop() {
        System.out.println("Bicycle is braking");
    }

    @Override
    public void accelerate() {
        System.out.println("Bicycle is accelerating");
    }
}
