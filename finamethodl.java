public class finamethodl {
    public static void main(String[] args) {
        try{
            int[] numbers={1,2,3};
        System.out.println(numbers[2]);
    }
     catch(Exception e){
            System.out.println("invalid operation");
        }
        finally{
            System.out.println("the try catch is finished");
        }
}}
