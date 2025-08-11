// This program prints all prime numbers between 1 and 1,000,000

package logical;

public class PrimeRange {
    public static void main(String[] args) {
        for (int j = 1; j < 1000000; j++) {
            int num = j;
            int count = 0;
            for (int i = 1; i<= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.println("prime");
            }
        }
    }
}