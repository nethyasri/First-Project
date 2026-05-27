public class defaultconstructor {
      int id;
    String name;

defaultconstructor(){
    id =101;
    name="abi";
}
void display(){
    System.out.println(id);
        System.out.println(name);

}
    public static void main(String[] args) {
        defaultconstructor s1=new  defaultconstructor();
        s1.display();
    }

}
    

