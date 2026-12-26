
class Que17 {
    public static void main(String[] args) {

        int arr[] = {0, 14, 0, 28, 9, 0, 35};

        int j = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

        while(j < arr.length) {
            arr[j] = 0;
            j++;
        }

        System.out.print("Compacted Row: [");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

            if(i < arr.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
