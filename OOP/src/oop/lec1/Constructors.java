package oop.lec1;

public class Constructors {
    public static void main(String[] args) {
        Student s1 = new Student(10,"Ankit Kumar Singh",85.56f); // Calls the parametrized constructor
        Student s2 = new Student(); // Calls the zero parameterized constructor
        Student s3 = new Student(s1); // Calls the third constructor which takes other Student class's object and acquires all it properties

        System.out.println(s1.roll);
        System.out.println(s1.name);
        System.out.println(s1.marks);
        System.out.println(s2.roll);
        System.out.println(s2.name);
        System.out.println(s2.marks);
        System.out.println(s3.roll);
        System.out.println(s3.name);
        System.out.println(s3.marks);
        s1.greeting();
        s2.greeting();
        s3.greeting();
    }
    static class Student{
        int roll;
        String name;
        float marks;


        void greeting(){
            System.out.println("Hello my name is : " + name);
        }
        Student(){
            this(0,"Unknown Name" , 00.00f);
        }
        Student(int roll, String name, float marks) {
            this.roll = roll;
            this.name = name;
            this.marks = marks;
        }
        Student(Student other){
            this.name = other.name;
            this.marks = other.marks;
            this.roll = other.roll;
        }

    }
}

