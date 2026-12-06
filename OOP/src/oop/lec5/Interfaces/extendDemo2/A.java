package oop.lec5.Interfaces.extendDemo2;

public interface  A {
    static void greeting(){
        System.out.println("Hey I am a static method");
    }
    default void fun(){
        System.out.println("I am in A and this method is a default interface method");
    }
}
