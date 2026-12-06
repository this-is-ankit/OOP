package oop.lec1;

public class Main {
    public static void main(String[] args) {
        int [] roll = new int[5];
        String[] name = new String[5];
        float [] marks = new float[5];
        Student [] students = new Student[5];
        Student ankit = new Student();
        ankit.marks = 95.56f;
        ankit.name = "Ankit Kumar";
        ankit.roll = 10;
        System.out.println(ankit.roll);
        System.out.println(ankit.marks);
        System.out.println(ankit.name );


    }
}
    class Student {
        int roll;
        String name;
        float  marks;
    }
