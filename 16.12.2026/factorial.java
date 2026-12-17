package recursion;
import java.util.Scanner;

public class factorial {
     int display(int n) {
       

        if(n==0||n==1) {
           
            return 1;
        }

        return n* display(n -1);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n value:");
        int n=sc.nextInt();
        factorial obj=new factorial();

        int result=obj.display(n);
        System.out.println(result);

    }
}