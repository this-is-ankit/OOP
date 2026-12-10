package oop.lec6.ObjectCloning;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human ankit = new Human(20,"Ankit Kumar");
//        Human twin = new Human(ankit);
        Human two = (Human)ankit.Clone();
        System.out.println(two.age + "  " + two.name);
    }
}
