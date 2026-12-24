
class Que19 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60};
        int n = arr.length;
        int k = 2;

        k = k % n;

        for(int i = 0; i < k; i++) {
            int first = arr[0];

            for(int j = 0; j < n-1; j++) {
                arr[j] = arr[j+1];
            }

            arr[n-1] = first;
        }

        System.out.print("Updated Shelf: [");

        for(int i = 0; i < n; i++) {
            System.out.print(arr[i]);

            if(i < n-1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
