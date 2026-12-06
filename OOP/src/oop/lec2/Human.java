package oop.lec2;

public class Human {
    static long population;
    int age;
    String name;
    boolean married;
    int salary;
    Human(int age,String name, boolean married,int salary){
        this.age = age;
        this.name = name;
        this.married = married;
        this.salary=salary;
//        this.population+=1;
        population+=1;
    }
}
