package oop.lec1;

public class WrapperExamples {
    public static void main(String[] args) {
        Integer a = 34;
        Integer b = 45;
        swap(a,b); //  It still wouldn't swap it because of the 'final' keyword used inside the working of Integer class
        System.out.println(a + " "  + b);
        final int n;
        n=10;
        System.out.println(n);
//        n=13; // Compilation error
        Student s = new Student();
        System.out.println(s);
        s.name = "Ankit kumar";
        System.out.println(s.name);
//        s = new Teachers(); // Compilation Error
    }
    static void swap (Integer a, Integer b){
        Integer temp = a;
        a=b;
        b=temp;
    }
    static final class Student{
        String name;
    }
    static final class Teachers{
        String name;
    }
}
