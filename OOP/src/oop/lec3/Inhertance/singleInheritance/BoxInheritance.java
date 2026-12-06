package oop.lec3.Inhertance.singleInheritance;

import oop.lec3.Inhertance.Box;

public class BoxInheritance extends Box {
   public double weight;
    public BoxInheritance(BoxInheritance old){
        super(old);
        this.weight = old.weight;
    }
    public BoxInheritance(double l, double h, double w, double weight) {
        super(l, h, w);// This is saying that call the parent class constructor
        this.weight = weight;
    }

    public BoxInheritance(int side,double weight){
        super(side);
        this.weight = weight;

    }
    public BoxInheritance(){
        super();
        this.weight = 0;
    }
}
