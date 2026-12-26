class Que28 {
    public static void main(String[] args) {

        int arr[][] = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };

        int n = 3;
        boolean found = false;

        for(int i = 0; i < n; i++) {

            int min = arr[i][0];
            int col = 0;

            for(int j = 1; j < n; j++) {
                if(arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            boolean max = true;

            for(int k = 0; k < n; k++) {
                if(arr[k][col] > min) {
                    max = false;
                    break;
                }
            }

            if(max == true) {
                System.out.println("Saddle Point: " + min +
                        " at (Row " + (i+1) + ", Col " + (col+1) + ")");
                found = true;
            }
        }

        if(found == false) {
            System.out.println("No Saddle Point Found");
        }
    }
}
