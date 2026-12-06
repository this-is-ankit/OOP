package oop.lec3.Encapsulation;

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.getAge());
        s.setAge(15);
        System.out.println(s.getAge());
        s.setAge(200);
        System.out.println(s.getAge());
    }
}
