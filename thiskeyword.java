public class thiskeyword {
    int x; 

public thiskeyword(int x){
    this.x=x;
}
public static void main(String[] args){
    thiskeyword myobj=new thiskeyword(5);
    System.out.println("value of x:"+myobj.x);
}
}