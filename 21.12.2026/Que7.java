import java.util.Scanner;
public class Que7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone, hazardous, priority;
        double weight, rate = 0;
        double baseCharge, heavyFee = 0, hazardFee = 0, total;
        zone = sc.next().charAt(0);
        weight = sc.nextDouble();
        hazardous = sc.next().charAt(0);
        priority = sc.next().charAt(0);
        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid Zone");
            sc.close();
            return;
        }
        baseCharge = weight * rate;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }
        if (hazardous == 'Y') {
            hazardFee = 500;
        }
        total = baseCharge + heavyFee + hazardFee;
        if (priority == 'Y') {
            total = total * 1.25;
        }
        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)  : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total   : Rs %.2f%n", total);
        sc.close();
    }
}
