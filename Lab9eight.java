
import java.util.Scanner;

public class Lab9eight {

    static int factorial(int n) {
        int fact = 1, i = 1;
        do {
            fact *= 1;
            i++;

        } while (i <= n);
        return fact;
    }

    static int power(int base, int exp) {
        int result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;

    }

    static int reverseNumber(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;

        }
        return reversed;

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====MENU====");
            System.out.println("1.Find Factorial");
            System.out.println("2. Find Power");
            System.out.println("3.Reverse a Number");
            System.out.println("4.Exit");
            System.out.print("Enter your choice");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter number : ");
                    input.nextInt();
                    System.out.print("Enter number :");
                    int n = input.nextInt();
                    System.out.print("Factorial=" + factorial(n));
                    break;
                case 2:
                    System.out.println("Enter base:");
                    int base = input.nextInt();
                    System.out.println("Enter exponent:");
                    int exp = input.nextInt();
                    System.out.println("Power=" + power(base, exp));
                    break;
                case 3:
                    System.out.print("Enter number:");
                    int num = input.nextInt();
                    System.out.println("Reversed=" + reverseNumber(num));
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
