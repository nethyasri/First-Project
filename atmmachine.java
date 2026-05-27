
import java.util.Scanner;

public class atmmachine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000;
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Current Balance: " + balance);
                    break;

                case 2:
                    try {
                        System.out.print("Enter amount to withdraw: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw > balance) {
                            System.out.println("Insufficient Balance!");
                        }else{
                         balance = balance - withdraw;
                        System.out.println("Withdrawal Successful");
                        System.out.println("Remaining Balance: " + balance);

                        }

                        
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter amount to deposit: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Invalid Deposit Amount!");
                        }
else{
                        balance = balance + deposit;
                        System.out.println("Deposit Successful");
                        System.out.println("Updated Balance: " + balance);
}
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the Atm System.");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 4);

        sc.close();
    }
}