import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class bufferreader {
    public static void main(String[] args) {
        try(BufferedReader br=new BufferedReader(new FileReader("file2.txt"))){
String line;
while((line=br.readLine())!=null){
    System.out.println(line);
}
        }catch(IOException e){
            System.out.println("error reading file");
        }
    }
}
