package oop.lec5.AbstractClasses;
class Dog extends Animal{
    public void sound(){
        System.out.println("Dog barks");
    }
    void eat(){
        System.out.println("Dog is eating");
    }
}
public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.sound();
    }
}
