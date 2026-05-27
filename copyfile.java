import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;



public class copyfile {
    public static void main(String[] args) {
        try(FileInputStream input=new FileInputStream("img.jpg");
            FileOutputStream output=new FileOutputStream("copy.jpg")){
       int i;
while ((i=input.read())!=-1){
    output.write(i);
}
System.out.println("file copied");
            }
            catch(IOException e){
                System.out.println("failed");
                e.printStackTrace();
            }
        }
    }
