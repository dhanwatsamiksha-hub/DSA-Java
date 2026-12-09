
import java.util.Scanner;

public class TowerOfHanoi {

    static void solve(int n, char source, char auxiliary, char destination) {
        if (n == 1) {
            System.out.println("Move disk 1 from "
                    + source + " to " + destination);
            return;
        }

        solve(n - 1, source, destination, auxiliary);

        System.out.println("Move disk " + n + " from "
                + source + " to " + destination);

        solve(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of disks (1 to 10): ");
        int n = sc.nextInt();

        if (n < 1 || n > 10) {
            System.out.println("Enter a number between 1 and 10.");
        } else {
            solve(n, 'A', 'B', 'C');
        }

        sc.close();
    }
}
