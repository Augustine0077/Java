//This is a simple banking Application program
import java.util.Scanner;

public class Main{
  static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Decalring variables
        double balance = 0;
        boolean isRunning = true;
        int choice;

while(isRunning)
    {
        System.out.println("-------------------------------");
        System.out.println("Welcome to the banking program");
        System.out.println("-------------------------------");
        System.out.println("1.SHOW BALANCE");
        System.out.println("2.DEPOSIT ");
        System.out.println("3.WITHDRAW ");
        System.out.println("4.EXIT");
        System.out.println("-------------------------------");

        System.out.println("Enter your choice (1 - 4): ");
        choice = sc.nextInt();
        switch (choice)

        {
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();
            case 3 -> balance -= withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("Invalid choice");
        }
    }

    System.out.println("Thankyou Have a nice day!");
        sc.close();
    }


    static void showBalance(double balance)
    {
        System.out.println("----------------------");
        System.out.printf("Your Balance is %.2f: ",balance);
    }


    static double deposit()
    {

        double amount;
        System.out.print("Enter amount to deposit: ");
        amount = sc.nextDouble();

        if(amount <0)
        {
            System.out.println("Amount cant be negative");
            return 0;
        }

        else {
            return amount;
        }
    }

    static  double withdraw(double balance)
    {
        int amount;
        System.out.print("Enter amount to withdraw: ");
        amount = sc.nextInt();
        if(amount > balance)
        {
            System.out.println("Insufficient funds");
            return 0;
        }

        else if (amount<0)
        {
            System.out.println("Amount cant be negative");
            return 0;
        }
        else {
            return amount;
        }

    }
}
