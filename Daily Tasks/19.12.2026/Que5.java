
import java.util.Scanner;
public class Que5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 6;
        int sum = 0;
        int num;
        for (int i = 1; i < n; i++) {
            num = sc.nextInt();
            sum = sum + num;
        }
        int expectedSum = n * (n + 1) / 2;
        int missing = expectedSum - sum;
        System.out.println("Missing Seal Number: " + missing);
        sc.close();
    }
}
