import java.io.File;

public class deletefolder {
    public static void main(String[] args) {
        File myobj=new File("C:\\Users\\nethy\\OneDrive\\Desktop\\java\\New folder");
        if(myobj.delete()){
            System.out.println("deleted the folder:"+myobj.getName());
        }
        else{
            System.out.println("failed");
        }
    }
}
