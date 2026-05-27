import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;



public class readfile {
    public static void main(String[] args) {
        File obj=new File("filename.txt");
        try(Scanner myreader=new Scanner(obj)){
            while (myreader.hasNextLine()){
                String data=myreader.nextLine();
                System.out.println(data);
            }

        }
        catch(FileNotFoundException e){
    System.out.println("an errror occured");
    e.printStackTrace();
        }
    }
}
