package oop.lec4.pkg1;

public class AccessControl  {
   protected int num = 9;
    String name;
    int[] arr;
    public AccessControl(int num){
        this.num = num;
    }
    public AccessControl(int num,String name , int [] arr){
        this.num = num;
        this.name = name;
        this.arr = arr;
    }
}
