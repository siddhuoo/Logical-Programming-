// This program checks if a number is a spy number

package logical;
import java.util.Scanner;

public class spy_number {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number :  ");
        int num =sc.nextInt();

        int sum=0,prid=1;
        while (num>0){
            System.out.println("spy number");
        }
        if (sum==prid){
            System.out.println("spy numbner");
        }
        else {
            System.out.println("not spy number");
        }
    }
}
