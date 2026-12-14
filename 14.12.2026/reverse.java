package array;
import java.util.Scanner;

public class reverse {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
         int [] a=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Orginal Array is:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();

        System.out.println("Reverse Array is:");
        for(int i=n-1;i>=0;i--){
            System.out.print(a[i]+" ");
        }

       sc.close();
    }
    
}
