package com.example.messima5.Q2;

public class Cat extends Animal implements Runnable {

    @Override
    public void makeSound() {
        System.out.println("Meow");
    }

    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }

    @Override
    public void run() {
        System.out.println("Cat is running");
    }
}
