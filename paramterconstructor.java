/*parametrized constructor */
public class paramterconstructor {
    int id;
    String name;

paramterconstructor(int i,String n){
    id=i;
    name=n;
}
void display(){
    System.out.println(id);
        System.out.println(name);

}
    public static void main(String[] args) {
        paramterconstructor s1=new  paramterconstructor(191,"abi");
        paramterconstructor s2=new paramterconstructor(101,"pooja");
        s1.display();
        s2.display();
    }

}