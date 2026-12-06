package com.tungdt;

import com.tungdt.OOP.Dog;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Dog dog = new Dog("DUDU", 2);
        dog.sleep();
        System.out.println(dog.getAge());

    }
}
