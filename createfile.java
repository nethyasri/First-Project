import java.io.File;
import java.io.IOException;
public class createfile {
    public static void main(String[] args) {
        try{
            File myobj=new File("filename.txt");
            if (myobj.createNewFile()){
                System.out.println("filecreated:"+myobj.getName());

            }
            else{
                System.out.println("file already exist");
            }
        }
        catch(IOException e){
            System.out.println("an error occured");
            e.printStackTrace();
        }

    }
}
