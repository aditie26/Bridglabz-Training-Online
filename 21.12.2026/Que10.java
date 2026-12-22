
import java.util.Scanner;
public class Que10{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int loaves=sc.nextInt();
        int buns=sc.nextInt();
        double bread=loaves*40.00;
        double butter=buns*15.00;
        double bag=5.00;
        double total=bread+butter+bag;
        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n",loaves,bread);
        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n",buns,butter);
        System.out.printf("Carry Bag Fee: Rs %.2f%n",bag);
        System.out.printf("Total Payable: Rs %.2f%n",total);
        sc.close();
    }
}
