import java.io.FileWriter;
import java.io.IOException;

public class writetofile {
    public static void main(String[] args) {
        try{
        FileWriter myWriter=new FileWriter("filename.txt");
        myWriter.write("files in java might be tricky,but fun enough");
        myWriter.close();
        System.out.println("succsfully wrote to the file");
    }
        catch(IOException e){
            System.out.println(("an error occured"));
            e.printStackTrace();

        }

    }
}

