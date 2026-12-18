package matrix;
import java.util.Scanner;
public class checksymmetric {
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


    boolean k=true;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            if(a[i][j]!=a[j][i])
            {
                k=false;  
                break;
                }    
            }
            if(k==false){
                break;
            }
            
    }
    if(k==true){
        System.out.println("The Matrix Is Symmetric!!");
    }
    else{
        System.out.println("The Matrix Is Not Symmetric!!");
    }

}
}
    
