package oop.lec2;

import jdk.swing.interop.SwingInterOpUtils;

public class InnerClass {
    static String college;
    static class Test{
        String name;
        public Test(String name){
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Test t = new Test("Ankit");
        System.out.println(t.name);
        InnerClass.college = "TMSL";
        System.out.println(college);
        Test b = new Test("Rahul");
        InnerClass.college = "IIT";
        System.out.println(b.name);
        System.out.println(college);
    }
}
