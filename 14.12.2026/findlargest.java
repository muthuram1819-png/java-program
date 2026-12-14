package array;
import java.util.Scanner;
import java.util.Arrays;
public class findlargest {
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Size of Array:");
    int n=sc.nextInt();
    int [] a=new int[n];
    System.out.println("Enter the values of Array:");
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    Arrays.sort(a);
    System.out.println(Arrays.toString(a));
    System.out.println("Greatest number is:"+a[n-1]);

     sc.close();
    }
    
}
