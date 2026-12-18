package matrix;
import java.util.Scanner;
public class diagonal {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of matrix:");
    int n=sc.nextInt();
    System.out.println("Enter the elements of matrix:");
    int [][] a=new int[n][n];
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            a[i][j]=sc.nextInt();
        }
    }
    System.out.println("matrix is:");
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        { 
                System.out.print(a[i][j]+" ");
            
        }
        System.out.println();
    }

    int sum=0;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            if(i==j || i+j==n-1)
            {
                sum=sum+a[i][j];
            }
        }
    }
    System.out.println("Sum of diagonal elements is:"+sum);
}
}
    
