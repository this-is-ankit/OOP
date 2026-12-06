package oop.lec2;

public class Singleton {
    private Singleton(){
        System.out.println("Singleton constructor called");
    }
    public static Singleton instance;
    public static Singleton getInstance(){
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
