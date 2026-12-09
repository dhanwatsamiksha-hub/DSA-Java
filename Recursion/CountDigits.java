
import java.util.Scanner;

public class CountDigits {

    static int count(int n) {
        if (n == 0) {
            return 0;
        }

        return 1 + count(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

        int result;

        if (n == 0) {
            result = 1;
        } else {
            result = count(n);
        }

        System.out.println("Total digits: " + result);

        sc.close();
    }
}
