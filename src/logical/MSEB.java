// This program prints a pattern of numbers

package logical;
public class MSEB {
    public static void main(String[] args) {
        int number = 0;
        for (int i = 1; i <= 6; i++) {
            number = number * 10 + 1;
            System.out.print(number + " ");
        }
    }
}
