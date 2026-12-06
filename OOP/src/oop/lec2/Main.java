package oop.lec2;

public class Main {
    public static void main(String[] args) {
        Human ankit = new Human(18,"Ankit Kumar",false,0);
        Human krishna = new Human(18,"Krishna Kumar",false,15000);
//        System.out.println(ankit.population); // This will also give the correct output , but from convention it is preferred to use class name instead of the object reference
        System.out.println(Human.population);
        greeting();
    }
     static void greeting(){
        System.out.println("Hello world");
    }

}
