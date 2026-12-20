import java.util.Arrays;
public class Que4 {
    public static void main(String[] args) {
        int arr[] = {3, 1, 3, 2, 1, 3, 4};
        int n = 7;
        Arrays.sort(arr);
        int count = 1;

        for(int i = 1; i < n; i++) {
            if(arr[i] == arr[i - 1]) {
                count++;
            }
            else {
                System.out.println(arr[i - 1] + " -> " + count + " player(s)");
                count = 1;
            }
        }
        System.out.println(arr[n - 1] + " -> " + count + " player(s)");
    }
}
