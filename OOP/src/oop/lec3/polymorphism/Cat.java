package oop.lec3.polymorphism;

public class Cat extends Animal{
    String name = "Cat";
    @Override
    void sound(){
        System.out.println("Meows");
    }
}
