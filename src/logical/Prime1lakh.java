// This program prints all prime numbers between 1 and 100,000

package logical;


// Show 1 to 1,00,000 only prime number
public class Prime1lakh {
    public static void main(String[] args) {
        System.out.println("inter the number: ");
         for (int j=1; j<=100000; j++){
             int num=j;
             int copy=num;
             int sum=0;
             while(num>0){
                 int rem =num%10;
                 sum=(sum%10)+rem;
                 num=num/10;
             }
         }
    }
}

