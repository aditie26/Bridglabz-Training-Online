
class Que16{
    public static void main(String[] args) {

        int count = 0;

        System.out.print("Primes (10-30): [");

        for(int i = 10; i <= 30; i++) {

            boolean prime = true;

            for(int j = 2; j < i; j++) {
                if(i % j == 0) {
                    prime = false;
                    break;
                }
            }

            if(prime) {
                if(count > 0) {
                    System.out.print(", ");
                }

                System.out.print(i);
                count++;
            }
        }

        System.out.println("] | Count: " + count);
    }
}
