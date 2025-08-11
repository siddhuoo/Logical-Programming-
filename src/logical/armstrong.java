// This program checks for Armstrong numbers in a given range

package logical;
public class armstrong {
    public static void main(String[] args) {
        for (int j = 1; j <= 100000; j++) {
            int num = j;
            int copy = num;
            int num2 = num;
            int digits = 0;
            while (num2 > 0) {
                digits++;
                num2=num2/10;
            }
            double sum=0.0;
            while (num > 0){
                int rem=num%10;
                sum=sum+Math.pow(rem,digits);
                num=num/10;
            }
            if (copy==sum){
                System.out.println(copy);
            }
        }
    }
}