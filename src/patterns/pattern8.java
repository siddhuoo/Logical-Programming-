// This program prints a pattern of 0s and 1s

package patterns;

public class pattern8 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            int num = 1;  // Start with 1 for odd positions
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                num = 1 - num;  // Toggle between 0 and 1
            }
            System.out.println();
        }
    }
}