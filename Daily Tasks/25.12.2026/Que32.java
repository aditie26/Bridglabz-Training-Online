
public class Que32 {
    public static void main(String[] args) {

        int[] arr = {70, 15, 50, 30, 65, 40};

        int minPrice = arr[0];
        int maxProfit = 0;
        int buy = 0;
        int sell = 0;

        for (int i = 1; i < arr.length; i++) {

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = minPrice;
                sell = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);
        System.out.println("Buy @ Rs " + buy + ", Sell @ Rs " + sell);
    }
}
