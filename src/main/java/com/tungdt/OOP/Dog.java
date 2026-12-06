package com.tungdt.OOP;

public class Dog extends Animal {

    private int age;
    public Dog(String name) {
        super(name);
    }

    public Dog(String name, int age) {
        this(name);
        setAge(age);
    }

    public int getAge() {
        return age;
    }

    private void setAge(int age) {
        if(age < 1) {
            System.out.println("Age khong duoc < 1");
        }else{
            this.age = age;
        }
    }

    @Override
    public void run() {
        System.out.println("Dog run!");
    }

    @Override
    public void makeSound() {
        System.out.println("Gau gau gau");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping!");
    }
}
