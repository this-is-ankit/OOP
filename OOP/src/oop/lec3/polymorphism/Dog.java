package oop.lec3.polymorphism;

public class Dog extends Animal{
    String name = "Dog";
    @Override
    void sound(){
        System.out.println("Barks");
    }
}
