// This program checks if a number is a sunny number

package logical;
import java.util.Scanner;

public class sunny_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :  ");
        int num = sc.nextInt();

        int n= num+1;
        double sq= Math.sqrt(n);
        if (sq-Math.floor(sq)==0){
            System.out.println("sunny number");
        }
        else {
            System.out.println("not sunny number");
        }
    }
}
