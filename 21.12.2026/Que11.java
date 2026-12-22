
import java.util.Scanner;
public class Que11{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double distance=sc.nextDouble();
        double mileage=sc.nextDouble();
        double petrolPrice=sc.nextDouble();
        int friends=sc.nextInt();
        double fuel=distance/mileage;
        double total=fuel*petrolPrice;
        double share=total/friends;
        System.out.printf("Fuel Needed : %.2f L%n",fuel);
        System.out.printf("Total Fuel Cost: Rs %.2f%n",total);
        System.out.printf("Share Per Head: Rs %.2f%n",share);
        sc.close();
    }
}
