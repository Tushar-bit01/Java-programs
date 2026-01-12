public class MultipleCatch{
    public static void main(String args[]){
        int arr[]=new int[5];
        try{
           arr[10]=30;
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array index error");
        }catch(Exception e){
            System.out.println("general exception");
        }
    }
}