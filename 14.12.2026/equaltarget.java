package array;
import java.util.Scanner;
public class equaltarget {
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Size of Array:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter the values of Array:");
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    System.out.println("Enter the target:");
    int t=sc.nextInt();
    System.out.println("Array is:");
    for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
    }
    System.out.println();
     int target=t;
     int [] arr=new int[2];
    for(int i=0;i<n-1;i++){
        for(int j=i+1;j<n;j++){
            if(a[i]+a[j]==target){
                arr[0]=a[i];
                arr[1]=a[j];
                
            }
        }

        if(arr[0]+arr[1]==target){
            break;
        }

    }
    System.out.println("The Two Number is:");
    for(int i=0;i<2;i++){
        System.out.print(arr[i]+" ");
    }

     sc.close();
    }
    
}
