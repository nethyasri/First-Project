import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class bufferedwriter {
    public static void main(String[] args) {
        try(BufferedWriter bw= new BufferedWriter(new FileWriter("filename.txt"))){
            bw.write("first line");
            bw.newLine();
            bw.write("hello");
            System.out.println("success");
        }catch(IOException e){
            System.out.println("failed");

        }
    }
}
