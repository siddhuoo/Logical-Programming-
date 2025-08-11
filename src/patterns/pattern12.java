// This program prints a pattern of numbers with a difference of 3

package patterns;

public class pattern12 {
    public static void main(String[] args) {
        for(int i=5; i>=1; i--){
             int num=0;
            for(int j=1; j<=i; j++){
              
                System.out.print(num+" ");
                num+=3;  
            }
            System.out.println();
        }
    }
}
