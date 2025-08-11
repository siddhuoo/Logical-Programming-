// This program prints a right-angled triangle pattern

package patterns;
public class example1 {
    public static void main(String[]args){
        for(int i=1;i<=5;i++ ){
            for (int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println(" ");
        }
    }
}
