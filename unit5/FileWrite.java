import java.io.FileOutputStream;
import java.io.IOException;

public class FileWrite{
    public static void main(String args[]){
        try{
            FileOutputStream fos=new FileOutputStream("test.txt");

        String s="Hello Tushar";
        fos.write(s.getBytes());

        fos.close();
        System.out.println("data written");
        }catch(IOException e){
            System.out.println(e);
        }
        
    }
}