package oop.lec3.Inhertance;

import oop.lec3.Inhertance.multilevel.Boxprice;
import oop.lec3.Inhertance.singleInheritance.BoxInheritance;

public class BoxMain {
    public static void main(String[] args) {
        Box box = new Box(4);
        Box b = new Box(box);
        System.out.println(box.l + " " + box.h + " "  + box.w);
        System.out.println(b.l + " " + b.h + " "  + b.w);
        BoxInheritance box3 = new BoxInheritance();
        System.out.println(box3.l + " " + box3.weight);
        BoxInheritance box4 = new BoxInheritance(3, 5, 4, 7);
        System.out.println(box4.l + " " + box4.h + " "  +  box4.w + " " + box4.weight);
        Boxprice box5 = new Boxprice();
        System.out.println(box5.w);
        Boxprice box6 = new Boxprice(4,5,6);
        System.out.println(box6.l + " " + box6.h + " "  + box6.w + " " + box6.cost + " " + box6.weight);
    }
}
