// This is a diamond pattern

package patterns;

public class pattern19 {
    public static void main(String[] args) {
        int n=5;
        for (int i=1;i<=n;i++){
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            for(int j=n-i+1;j<=n;j++){
                System.out.print(j);
            }
            for(int j=n-1;j>=n-i+1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
        for (int i=n-1;i>=1;i--){
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            for(int j=n-i+1;j<=n;j++){
                System.out.print(j);
            }
            for(int j=n-1;j>=n-i+1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}