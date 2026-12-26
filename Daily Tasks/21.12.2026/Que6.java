
import java.util.Scanner;
public class Que6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income, tax = 0, cess, totalTax, netIncome;
        income = sc.nextDouble();
        if (income > 1200000)
            tax = 20000 + 50000 + (income - 1200000) * 0.15;
        else if (income > 700000)
            tax = 20000 + (income - 700000) * 0.10;
        else if (income > 300000)
            tax = (income - 300000) * 0.05;
        cess = tax * 0.04;
        totalTax = tax + cess;
        netIncome = income - totalTax;
        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netIncome);
        sc.close();
    }
}
