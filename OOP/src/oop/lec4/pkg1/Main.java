package oop.lec4.pkg1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        AccessControl A = new AccessControl(5,"Ankit kumar" , new int[]{45,88,2});
        System.out.println(Arrays.toString(A.arr));
    }
}
