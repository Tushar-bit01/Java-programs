public class Throwws{
    static void divide() throws ArithmeticException{
        int a=10/0;
         System.out.println("good code");
    }
    public static void main(String args[]){
        divide();
    }
}