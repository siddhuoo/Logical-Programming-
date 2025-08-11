// This program finds the missing element in a given array

package logical;

public class MissingElement {
    public static void main(String[]args) {
        int arr[]={1,2,4,5};
        int sum=0;
        for (int i=1;i<=5;i++) {
            sum=sum+i;
        }
        System.out.println("Total sum of series 1to5 :"+sum);
        int arr_sum=0;
        for (int j=0;j<arr.length;j++){
            arr_sum=arr_sum+arr[j];
        }
        System.out.println("Current Element Present in Arry sum : "+arr_sum);
        System.out.println("missing number is :"+(sum-arr_sum));
    }
}
