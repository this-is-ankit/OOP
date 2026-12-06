package oop.lec2;

public class SingletonClassUse {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println(s1==s2); // This will give true because both
        //object reference variables refers to the same object that was
        //created only once
    }
}
