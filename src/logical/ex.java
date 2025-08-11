// This program calculates the grade of a student based on their marks

package logical;
import java.util.Scanner;

public class ex{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        // Name of a Student
        System.out.println("Enter Name of a Student: ");
        String name=sc.nextLine();

        // Total Subject Marks
        int Totalsubject=5;
        int[]Marks=new int[Totalsubject];
        int total=0;

        System.out.println("Enter Marks for 5 sub:");
        for(int i=0; i<Totalsubject;i++){
            System.out.println("Subject "+(i+1)+": ");
            Marks[i]=sc.nextInt();
            total+=Marks[i];
        }

        // Calculate %
        Double percentage=(double)total/(Totalsubject*100)*100;

        //Grade
        char Grade;
        if (percentage >=90){
            Grade='A';
        } else if (percentage>=80) {
            Grade='B';
        } else if (percentage>=70) {
            Grade='C';
        } else if (percentage>=60) {
            Grade='D';
        } else {
            Grade='F';
        }
        System.out.println("------Result---------");
        System.out.println("Student Name:- "+name);
        System.out.println("Total Marks:- "+total+"/500");
        System.out.println("percentage:- "+percentage+"/100");
        System.out.println("Grade:-"+Grade);

        sc.close();
    }
}