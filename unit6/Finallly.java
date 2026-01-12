public class Finallly{
    public static void main(String args[]){
        try{
            int a=10/0;
        }catch(ArithmeticException e){
            System.out.println("maths error");
        }finally{
            System.out.println("I always execute");
        }
    }
}