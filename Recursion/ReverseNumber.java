
import java.util.Scanner;

public class ReverseNumber {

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

        int num = Math.abs(n);
        int result = reverse(num, 0);

        if (n < 0) {
            result = -result;
        }

        System.out.println("Reversed number: " + result);

        sc.close();
    }
}
