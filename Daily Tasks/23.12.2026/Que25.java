
import java.util.Scanner;

class Que25 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int total = a + b + c;

        double percentage = total / 3.0;
        double score = percentage / 10.0;

        String standing = "";

        if(a < 40 || b < 40 || c < 40) {
            standing = "Fail";
        }
        else if(score >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            standing = "First Division with Distinction";
        }
        else if(score >= 6.0) {
            standing = "First Division";
        }
        else if(score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s", percentage, score, standing);
    }
}
