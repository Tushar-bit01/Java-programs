public class Throww{
    static void checkage(int age){
        if(age<18){
            throw new ArithmeticException("error occured");
        }
        System.out.println("age printed");
    }
    public static void main(String args[]){
       checkage(10);
}}