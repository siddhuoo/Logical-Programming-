// This program checks if a number is both prime and a palindrome.

package logical;
import java.util.Scanner;

public class primenumber {
   public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("inter the number ");
        int num= sc.nextInt();

        int count=0;
        for(int  i=1; i<=num; i++ ){
            if( num%i==0){
                count++;
            }
        }
         int copy=num;
         int sum=0;
         while (num>0){
            int rem=num%10;
            sum=(sum%10)+rem;
            num=num/10;
         }
        if (count==2 && copy==sum){
            System.out.println("This number is prime and palindrome");
        }
        else {
            System.out.println(" This number is not prime or palindrome");
        }
    }
}