
import java.util.Scanner;

public class Factorial {

    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (n > 12) {
            System.out.println("Please enter a number from 0 to 12.");
        } else {
            System.out.println("Factorial: " + factorial(n));
        }

        sc.close();
    }
}
