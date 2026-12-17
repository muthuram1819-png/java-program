package recursion;
import java.util.Scanner;

public class sumofn {
      int sum=0;
     void display(int n) {
       

        if(n==0) {
            System.out.println("Sum of n is:"+sum);
            return;
        }
        sum+=n;

        display(n -1);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n value:");
        int n=sc.nextInt();
        sumofn obj=new sumofn();

        obj.display(n);

    }
}