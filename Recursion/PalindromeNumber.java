
import java.util.Scanner;

public class PalindromeNumber {

    static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }

        return reverse(n / 10, rev * 10 + n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not a palindrome number.");
        } else if (n == reverse(n, 0)) {
            System.out.println("It is a palindrome number.");
        } else {
            System.out.println("It is not a palindrome number.");
        }

        sc.close();
    }
}
