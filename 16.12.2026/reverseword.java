package string;
import java.util.Scanner;

public class reverseword {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String s=sc.nextLine();
        String []a=s.split(" ");
        System.out.println("The String is:" + s);
        System.out.println("After reversing the words:");
        for(int i=a.length-1;i>=0;i--){
            System.out.print(a[i]+" ");
        }
        sc.close();
    }
 
    
}
