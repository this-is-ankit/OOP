package oop.lec4.pkg2;

import oop.lec4.pkg1.A;

public class Sub extends A {

    public static void main(String[] args) {
    Sub s = new Sub();
        System.out.println(s.num);
    }
}
class subsub extends Sub{
    public static void main(String[] args) {
        subsub a = new subsub();
        System.out.println(a.num);
    }
}
