// This is a pattern to find largest and smallest numbers in an array

package patterns;
import java.util.Scanner;

public class pattern17 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int lg = arr[0];
        int sm = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > lg) {
                lg = arr[i];
            }
            if (arr[i] < sm) {
                sm = arr[i];
            }
        }
        System.out.println("Largest: " + lg);
        System.out.println("Smallest: " + sm);
        sc.close();
    }
}