public class NestedTry{
    public static void main(String args[]){
        try{
            try{
                int a=10/0;
                System.out.println(a);
            }catch(ArithmeticException e){
                System.out.println("error occured ");
            }
            int arr[]=new int[5];
            arr[10]=89;
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array error occured");
        }
    }
}