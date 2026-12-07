package oop.lec6.Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class customArrayList {
     private int[] data;
     private static int DEFAULT_SIZE = 10;
     private int size = 0;

    public customArrayList() {
        this.data = new int[DEFAULT_SIZE];
    }
    public void add(int num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }

    private void resize() {
        int[] temp = new int[data.length *2];
        for(int i=0;i<data.length;i++){
            temp[i] = data[i];
        }
        data = temp;
    }

    private boolean isFull() {
        return size == data.length;
    }
    public int remove() {
        int removed = data[--size];
        return removed;
    }
    public int get(int index){
        return data[index];
    }
    public int size(){
        return size;
    }
    public void set(int index , int value){
        data[index] = value;
    }

    @Override
    public String toString() {
        return "customArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public static void main(String[] args) {
//        ArrayList list = new ArrayList();
        customArrayList list = new customArrayList();
        list.add(45);
        list.add(5);
        list.add(10);
        System.out.println(list.toString());
        System.out.println(list.remove());
        System.out.println(list.get(0));
        list.set(1,55);
        System.out.println(list.size());
        System.out.println(list.toString());

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("ddjd");
    }
}
