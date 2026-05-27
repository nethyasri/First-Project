import java.io.File;

public class deletefile {
    public static void main(String[] args) {
        File obj=new File("filename.txt");
if (obj.delete()){
    System.out.println("delete the file:"+obj.getName());
}else{
    System.out.println("failed");
}
    }
    
}
