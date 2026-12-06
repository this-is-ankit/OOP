import java.util.ArrayList;
import java.util.Scanner;

public class ArrayLi {
    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>(5);
//        list.add(5);
//        list.add(6);
//        list.add(10);
//        list.add(5);
//        list.add(6);
//        list.add(10);
//        list.add(5);
//        list.add(6);
//        list.add(10);
//        list.add(5);
//        list.add(6);
//        list.add(10);
//        System.out.println(list.contains(100));
//        list.set(0,99);
//        list.remove(6);
//        for (Integer integer : list) {
//            System.out.println(integer);
//        }
        Scanner in = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list2 = new ArrayList<>();
        for(int i=0;i<3;i++){
            list2.add(new ArrayList<>());
        }
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                list2.get(i).add(in.nextInt());
            }
        }
        System.out.println(list2);
        in.close();
    }
}
