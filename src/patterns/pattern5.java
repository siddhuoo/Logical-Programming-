// This program prints a pattern of numbers and letters

package patterns;

public class pattern5 {
     public static void main(String[]args) {
        for(int i=1;i<=5;i++){
          for(int j=1;j<=5;j++){
            if(j%2==0){
                System.out.print("k");
            }
            else{
                System.out.println(j);
            }
          }
        }
    }
}
