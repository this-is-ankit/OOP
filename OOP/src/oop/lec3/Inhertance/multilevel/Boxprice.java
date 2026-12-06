package oop.lec3.Inhertance.multilevel;

import oop.lec3.Inhertance.singleInheritance.BoxInheritance;

public class Boxprice extends BoxInheritance {
     public double cost;
    public Boxprice(){
        super(); // By default it is present there
        this.cost =-1;
    }
    public Boxprice(Boxprice other){
        super(other);
        this.cost = other.cost;
    }

    public Boxprice(double l, double h, double w, double weight, double cost) {
        super(l, h, w, weight);
        this.cost = cost;
    }
    public Boxprice(int side,double weight,double cost){
        super(side,weight);
        this.cost = cost;
    }

}

