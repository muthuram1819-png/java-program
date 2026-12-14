package array;
import java.util.Scanner;
public class movezerolast{
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Size of Array:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter the values of Array:");
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    
    for(int i=0;i<n;i++){
        if(a[i]==0){
            for(int j=i;j<n-1;j++){
                a[j]=a[j+1];
            }
            a[n-1]=0;
            i--;
        }
     
    }
    System.out.println("After moving zero to last:");

    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
    sc.close();
}
}
