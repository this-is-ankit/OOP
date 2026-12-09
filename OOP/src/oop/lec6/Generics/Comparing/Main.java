package oop.lec6.Generics.Comparing;

public class Main {
    public static void main(String[] args) {
        Student ankit = new Student(10,97.56f);
        Student kaku = new Student(11,95.53f);

        if(ankit.compareTo(kaku) < 0){
            System.out.println("Ankit has more marks than kaku");
        }
        else
            System.out.println("Kaku has more marks than Ankit");
    }
}
