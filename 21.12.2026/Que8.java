import java.util.Scanner;
public class Que8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour, minute;
        double h, m, angle;
        hour = sc.nextInt();
        minute = sc.nextInt();
        h = (hour % 12) * 30 + minute * 0.5;
        m = minute * 6;
        angle = Math.abs(h - m);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Hand Angle: " + angle + " degrees");
        sc.close();
    }
}
