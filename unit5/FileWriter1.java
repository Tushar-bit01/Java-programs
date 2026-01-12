import java.io.FileWriter;
import java.io.IOException;

public class FileWriter1{
    public static void main(String args[]){
        try{
            FileWriter fw=new FileWriter("test.txt");

            fw.write(" continuing the sentence");

            fw.close();
        }catch(IOException e){
            System.out.println(e);
        }
        
    }
}