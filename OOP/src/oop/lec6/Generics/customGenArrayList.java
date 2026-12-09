package oop.lec6.Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class customGenArrayList<T> {
    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    public customGenArrayList() {
        this.data = new Object[DEFAULT_SIZE];
    }
    public void add(T num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }

    private void resize() {
        Object[] temp = new Object[data.length *2];
        for(int i=0;i<data.length;i++){
            temp[i] = data[i];
        }
        data = temp;
    }

    private boolean isFull() {
        return size == data.length;
    }
    public T remove() {
        T removed = (T)data[--size];
        return removed;
    }
    public T get(int index){
        return (T)data[index];
    }
    public int size(){
        return size;
    }
    public void set(int index , T value){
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
        customGenArrayList<Integer> list = new customGenArrayList<>();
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
