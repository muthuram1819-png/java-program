package matrix;
import java.util.Scanner;
public class checkidentity {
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
    boolean d=false;
    boolean l=false;
    for(int i=0;i<n;i++)
    {
        d=false;
        l=false;
        for(int j=0;j<n;j++)
        {
            if(i==j)
            {
                if(a[i][j]==1){
                    d=true;  
                }
                else{
                    d=false;
                }
            }
            else{
                if(a[i][j]==0){
                    l=true;
                }
                else{
                    l=false;
                }
            }
        }
        if(d==false|| l==false){
            k=false;
            break;
        }
    }
    if(d==true && l==true && k==true){
        System.out.println("The Matrix Is Identity!!");
    }
    else{
        System.out.println("The Matrix Is Not Identity!!");
    }

}
}
    
