
public class Main {
    public static void main(String[] args) {
        int units[] = {180, 220, 195, 310, 275, 200};
        int sum = 0;
        int peak = units[0];
        int peakMonth = 1;
        int count = 0;
        for (int i = 0; i < 6; i++) {
            sum = sum + units[i];
            if (units[i] > peak) {
                peak = units[i];
                peakMonth = i + 1;
            }
        }
        float avg = (float) sum / 6;
        for (int i = 0; i < 6; i++) {
            if (units[i] > avg) {
                count++;
            }
        }
        System.out.println("Average: " + avg);
        System.out.println("Peak Month: " + peakMonth);
        System.out.println("Highest Units: " + peak);
        System.out.println("Above Average Months: " + count);
    }
}
