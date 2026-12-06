package oop.lec3.Encapsulation;

public class Student {
    private int Age;
    public int getAge(){
        return Age;
    }
    public void setAge(int age){
        if(age >=0 && age<=150){
            this.Age = age;
        }
        else {
            System.out.println("Invalid Age");
        }
    }
}
