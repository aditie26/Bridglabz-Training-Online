
import java.util.Scanner;

class Que24 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        String view = "No";
        String edit = "No";
        String delete = "No";

        if((code & 1) != 0) {
            view = "Yes";
        }

        if((code & 2) != 0) {
            edit = "Yes";
        }

        if((code & 4) != 0) {
            delete = "Yes";
        }

        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}
