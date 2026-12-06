package oop.lec3.polymorphism;

public class Main {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
        System.out.println(a.name);
        a = new Cat();
        a.sound();
        System.out.println(a.name);
        a = new Animal();
        a.sound();
        System.out.println(a.name);
    }
}
