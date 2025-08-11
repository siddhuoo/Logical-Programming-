// This program checks if a number is a perfect number

package logical;
import java.util.Scanner;

public class perfact_number {
    public static void main(String[] args) {
        Scanner rs = new Scanner(System.in);
        System.out.println("enter a number :  ");
        int num = rs.nextInt();
         int sum=0;

        for(int i=1; i<num; i++){
            if(num % i == 0){
                sum =sum+i;
            }
        }
            if(sum == num) {
                System.out.println("perfact number");
            } else {
                System.out.println("not perfact number");
        }
    }
}

 
