import java.util.Scanner;

public class grade {
    
 public static String getGrade(double avg) {

        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter mark1: ");
        int mark1=sc.nextInt();
        System.out.print("enter marK2: ");
        int mark2=sc.nextInt();
        System.out.print("enter mark3: ");
        int mark3=sc.nextInt();
        System.out.print("enter mark4: ");
        int mark4=sc.nextInt();
        System.out.print("enter mark5: ");
        int mark5=sc.nextInt();
        int total=mark1+mark2+mark3+mark4+mark5;
        double average=total/5;
        String grade = getGrade(average);
        System.out.println("Average = "+average+"%");
        System.out.println(" Grade = "+grade);
        sc.close();
    }
}

