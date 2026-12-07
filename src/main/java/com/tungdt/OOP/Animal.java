package com.tungdt.OOP;
import com.tungdt.OOP.interfaces.Run;

public abstract class Animal implements Run {
    protected String name;

    public void run(){}
    public Animal(String name) {
        this.name = name;
    }

    public abstract void makeSound();

    public void sleep() {
        System.out.println("Speeping");
    }

    public final void animal() {
        System.out.println("It is an animal!");
    }

}
