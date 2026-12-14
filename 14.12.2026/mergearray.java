package array;
import java.util.Scanner;
public class mergearray {
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Size of Array1:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter the values of Array1:");
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }

   System.out.println("Enter the Size of Array2:");
    int n2=sc.nextInt();
    int [] b=new int[n2];
    int [] c=new int[n+n2];
    System.out.println("Enter the values of Array2:");
    for(int i=0;i<n2;i++){
        b[i]=sc.nextInt();
    }
    System.out.println("Array 1:");
    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
    System.out.println();
    System.out.println("Array 2:");
    for(int i=0;i<n2;i++){
        System.out.print(b[i]+" ");
    }
    System.out.println();
    System.out.println("Merged Array:");
    for(int i=0;i<n;i++){
        c[i]=a[i];

    }
    int m=n+n2;
    int l=0;
    for(int i=n;i<m;i++){
        c[i]=b[l];
        l++;

    }
    for(int i=0;i<m;i++){
        System.out.print(c[i]+" ");
    }


     sc.close();
    }
    
}
