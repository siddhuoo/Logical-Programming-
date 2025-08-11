// This program prints a pattern of uppercase letters

package patterns;

public class pattern15 {
      public static void main(String[] args) {
       char ch = 69;
        for(int i=5; i>=1; i--){
             
            for(int j=1; j<=i; j++){
              
                System.out.print(ch+" ");
                ch--;  
            }
            System.out.println( );
        }
    }
}
