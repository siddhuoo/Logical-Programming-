// This program prints a pattern of numbers with a difference of 5

package patterns;

public class pattern13 {
     public static void main(String[] args) {
        int num=10;
        for(int i=5; i>=1; i--){
             
            for(int j=1; j<=i; j++){
              
                System.out.print(num+" ");
                num+=5;  
            }
            System.out.println();
        }
     }   
}
