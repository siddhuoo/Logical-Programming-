// This program prints a right-angled triangle pattern

package patterns;

public class pattern9 {
    public static void main(String[] args) {
        for (int i=1;i<=5;i++){
            for(int j=5;j>=i;j--){
                System.out.print("*  ");
            }
            System.out.println();
        }
     }
 }
    