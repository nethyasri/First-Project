public class multipleexception {
    public static void main(String[] args) {
        try{
            int[] numbers={1,2,3};
        System.out.println(numbers[2]);
        int result=4/2;
        }
        catch(ArrayIndexOutOfBoundsException e){
System.out.println("array index not found");
        }
        catch(ArithmeticException e){
            System.out.println("invalid operation");
        }
        catch(Exception e){
System.out.println("something went wrong");
        }
    }
    
}
