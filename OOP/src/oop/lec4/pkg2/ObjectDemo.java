package oop.lec4.pkg2;

public class ObjectDemo {
    int n;
    public ObjectDemo(int i) {
        this.n = i;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
//
//    @Override
//    protected void finalize() throws Throwable {
//        super.finalize();
//    }

    @Override
    public String toString() {
        return super.toString();
    }

    public static void main(String[] args) {
        ObjectDemo obj = new ObjectDemo(34);
        System.out.println(obj.hashCode());
        ObjectDemo obj2 = new ObjectDemo(45);
        System.out.println(obj2.hashCode());

    }
}
