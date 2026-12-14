package array;
import java.util.Scanner;

public class missingnumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int []a=new int[n];
        System.out.println("Enter the value of array:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();

        }
        int total=(n+1)*(n+2)/2;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=a[i];
        }
        int b=total-sum;
        System.out.println("Missing Value is:"+b);
        
        sc.close();

    }
    
}
