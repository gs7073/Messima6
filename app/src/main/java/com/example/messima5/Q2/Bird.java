package com.example.messima5.Q2;

public class Bird extends Animal implements Flyable {

    @Override
    public void makeSound() {
        System.out.println("Tweet tweet");
    }

    @Override
    public void eat() {
        System.out.println("Bird is eating");
    }

    @Override
    public void fly() {
        System.out.println("Bird is flying");
    }
}
