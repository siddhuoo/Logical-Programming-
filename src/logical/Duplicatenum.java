// This program finds duplicate numbers in an array

package logical;
public class Duplicatenum {
    public static void main(String[] args) {

        int[]arr={1,2,3,2,2,3,4,1,5,7,9};
        for (int i=0; i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                }
            }
        }
    }
}
