public class bank {
    public static void main(String[] args) {
     try{
        int balance=5000;
     int withdraw=20000;
     int result=balance/0;
    System.out.println(result);   
    }   
    catch(ArithmeticException e){
        System.out.println("transaction error");
    }
    finally{
        System.out.println("thank you visit again");
    }
}
}
