package oop.lec6.ExceptionHandling;

public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b =0;
        try {
//            int c = divide(a, b);
            String name = "Ankit";
                    if(name.equals("Ankit")){
                        throw new MyCutomException("Name is Ankit Kumar");
            }
        }
        catch (MyCutomException e){
            System.out.println(e.getMessage());
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("This will always execute irrespective of the expection");
        }
    }
    static int divide(int a ,int b) throws  ArithmeticException{
        if (b==0){
            throw new ArithmeticException("Please do not divide by zero");
        }
        return a/b;
    }
}
