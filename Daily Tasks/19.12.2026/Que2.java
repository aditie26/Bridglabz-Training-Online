public class Que2 {
    public static void main(String[] args) {
        int temp[] = {4, -15, 6, 9, 7, 11};
        boolean found = false;
        for (int i = 0; i < 6; i++) {
            if (temp[i] < -10) {
                continue;
            }
            if (temp[i] > 8) {
                System.out.println("spike detected!");
                System.out.println("Position: " + (i + 1));
                System.out.println("Temperature: " + temp[i]);
                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("All Safe");
        }
    }
}
