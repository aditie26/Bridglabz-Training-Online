import java.util.Scanner;

class Que22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        int peak = sc.nextInt();
        int weekend = sc.nextInt();
        int breakfast = sc.nextInt();

        double rate = 0;

        switch(room) {
            case 'S':
                rate = 2500;
                break;

            case 'D':
                rate = 4000;
                break;

            case 'U':
                rate = 7000;
                break;

            default:
                System.out.println("Invalid Room Type");
                return;
        }

        if(peak == 1) {
            rate = rate + (rate * 25 / 100);
        }

        if(weekend == 1) {
            rate = rate + 500;
        }

        if(breakfast == 1) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f", nights, total);
    }
}
