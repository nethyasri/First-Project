import java.util.Scanner;
public class studentgrade{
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
        int total = 0;
        System.out.print("Enter number of grades (1 to 5): ");
        int count = sc.nextInt();
        if (count < 1 || count > 5) {
            System.out.println("Invalid number!");
            return;
        }
        for (int i = 1; i <= count; i++) {
            System.out.print("Enter mark " + i + ": ");
            int mark = sc.nextInt();

            total += mark;
        }
        double average = (double) total / count;
        String grade = getGrade(average);
        System.out.println("Average = " + average);
        System.out.println("Letter Grade = " + grade);
        sc.close();
    }
}
